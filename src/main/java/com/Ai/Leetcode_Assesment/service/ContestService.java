package com.Ai.Leetcode_Assesment.service;
import com.Ai.Leetcode_Assesment.dto.request.ContestSubmitRequest;
import com.Ai.Leetcode_Assesment.dto.response.ContestResponse;
import com.Ai.Leetcode_Assesment.dto.response.ContestResultResponse;
import com.Ai.Leetcode_Assesment.entity.*;
import com.Ai.Leetcode_Assesment.exception.ResourceNotFoundException;
import com.Ai.Leetcode_Assesment.repository.ContestResultRepository;
import com.Ai.Leetcode_Assesment.repository.ContestSessionRepository;
import com.Ai.Leetcode_Assesment.repository.ProblemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
@RequiredArgsConstructor
@Slf4j
public class ContestService {
    private final ContestSessionRepository contestSessionRepository;
    private final ContestResultRepository contestResultRepository;
    private final PointsService pointsService;
    private final ProblemRepository problemRepository;
    public boolean isContestDay(){
        DayOfWeek today= LocalDate.now().getDayOfWeek();
        return today==DayOfWeek.SATURDAY || today==DayOfWeek.SUNDAY;
    }
    public ContestResponse startContest(User user){
        if(!isContestDay()){
            throw new RuntimeException("Contest Only on "+ "Saturday and Sundary!");
        }
        LocalDateTime todayDateTime =
                LocalDate.now().atStartOfDay();
        Optional<ContestSession> existing =
                contestSessionRepository
                        .findByUserAndContestDate(
                                user, todayDateTime);        if(existing.isPresent()){
            return mapToResponse(existing.get());
        }
        LocalDate weekStart=LocalDate.now().with(DayOfWeek.MONDAY);
        List<Problem> weekProblems=problemRepository.findByUserAndWeekStart(user,weekStart);
        if(weekProblems.size()<3){
            throw new RuntimeException(
                "Solve at least 3 problems"+ "this week first");
        }
        Collections.shuffle(weekProblems);
        List<Problem> selected=weekProblems.subList(0,3);
        ContestSession session = ContestSession
                .builder()
                .user(user)
                .contestDate(todayDateTime)
                .totalQuestions(3)
                .solvedCount(0)
                .failedCount(0)
                .totalScore(0)
                .status(ContestStatus.IN_PROGRESS)
                .build();
        contestSessionRepository.save(session);
        return ContestResponse.builder()
                .id(session.getId())
                .contestDate(session.getContestDate())
                .totalQuestions(3)
                .solvedCount(0)
                .failedCount(0)
                .totalScore(0)
                .status(session.getStatus().name())
                .results(selected.stream().map(p-> ContestResultResponse.builder()
                        .id(p.getId())
                        .problemTitle(p.getTitle())
                        .difficulty(p.getDifficulty().name())
                        .build()).collect(Collectors.toList()))
                .build();
    }
    public ContestResponse submitProblem(ContestSubmitRequest request,User user){
        ContestSession session=contestSessionRepository.findById(request.getContestSessionId()).orElseThrow(()->new ResourceNotFoundException("Contest Not Found"));
        Problem problem=problemRepository.findById(request.getProblemId()).orElseThrow(()->new ResourceNotFoundException("problem not found"));
        ResultStatus status = ResultStatus
                .valueOf(request.getStatus()
                        .toUpperCase());

        int score = 0;
        if(status==ResultStatus.SOLVED){
            score=calculateScore(request.getTimeTaken());
            pointsService.addContestPoints(user, request.getTimeTaken());
        }else{
            pointsService.deductPoints(user,"Contest problem Failed");
        }
        ContestResult result=ContestResult.builder()
                .contestSession(session)
                .problem(problem)
                .code(request.getCode())
                .language(request.getLanguage())
                .status(status)
                .timeTaken(request.getTimeTaken())
                .score(score)
                .build();
        contestResultRepository.save(result);
        if (status == ResultStatus.SOLVED) {
            session.setSolvedCount(
                    session.getSolvedCount() + 1);
        } else {
            session.setFailedCount(
                    session.getFailedCount() + 1);
        }

        session.setTotalScore(
                session.getTotalScore() + score);

        int total = session.getSolvedCount()
                + session.getFailedCount();
        if (total >= session
                .getTotalQuestions()) {
            session.setStatus(
                    ContestStatus.COMPLETED);
        }

        contestSessionRepository.save(session);
        return mapToResponse(session);
    }
    private int calculateScore(int timeTaken) {
        if (timeTaken <= 1800) return 100;
        if (timeTaken <= 3600) return 75;
        if (timeTaken <= 5400) return 50;
        return 25;
    }
    private ContestResponse mapToResponse(
            ContestSession session) {
        return ContestResponse.builder()
                .id(session.getId())
                .contestDate(
                        session.getContestDate())
                .totalQuestions(
                        session.getTotalQuestions())
                .solvedCount(
                        session.getSolvedCount())
                .failedCount(
                        session.getFailedCount())
                .totalScore(
                        session.getTotalScore())
                .status(
                        session.getStatus().name())
                .build();
    }
}
