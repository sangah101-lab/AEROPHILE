package dto;

public class QnaDto {

    private int qnaId;
    private String qnaTitle;
    private String qnaContent;
    private String memberId;
    private int qnaHit;
    private String createdAt;
    private String updatedAt;
    private String qnaAnswer;
    private String answerId;
    private String answerDate;


    // 기본 생성자

    public QnaDto() {

    }


    // 전체 생성자

    public QnaDto(int qnaId, String qnaTitle, String qnaContent,
                  String memberId, int qnaHit, String createdAt,
                  String updatedAt, String qnaAnswer,
                  String answerId, String answerDate) {

        this.qnaId = qnaId;
        this.qnaTitle = qnaTitle;
        this.qnaContent = qnaContent;
        this.memberId = memberId;
        this.qnaHit = qnaHit;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.qnaAnswer = qnaAnswer;
        this.answerId = answerId;
        this.answerDate = answerDate;

    }


    // Getter & Setter

    public int getQnaId() {
        return qnaId;
    }

    public void setQnaId(int qnaId) {
        this.qnaId = qnaId;
    }

    public String getQnaTitle() {
        return qnaTitle;
    }

    public void setQnaTitle(String qnaTitle) {
        this.qnaTitle = qnaTitle;
    }

    public String getQnaContent() {
        return qnaContent;
    }

    public void setQnaContent(String qnaContent) {
        this.qnaContent = qnaContent;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public int getQnaHit() {
        return qnaHit;
    }

    public void setQnaHit(int qnaHit) {
        this.qnaHit = qnaHit;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getQnaAnswer() {
        return qnaAnswer;
    }

    public void setQnaAnswer(String qnaAnswer) {
        this.qnaAnswer = qnaAnswer;
    }

    public String getAnswerId() {
        return answerId;
    }

    public void setAnswerId(String answerId) {
        this.answerId = answerId;
    }

    public String getAnswerDate() {
        return answerDate;
    }

    public void setAnswerDate(String answerDate) {
        this.answerDate = answerDate;
    }

}