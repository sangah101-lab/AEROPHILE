package dto;

public class NoticeDto {

    private int noticeId;
    private String noticeTitle;
    private String noticeContent;
    private String memberId;
    private int noticeHit;
    private String createdAt;
    private String updatedAt;

    public NoticeDto() {
        super();
    }

    public NoticeDto(int noticeId, String noticeTitle,
            String noticeContent, String memberId,
            int noticeHit, String createdAt, String updatedAt) {

        super();

        this.noticeId = noticeId;
        this.noticeTitle = noticeTitle;
        this.noticeContent = noticeContent;
        this.memberId = memberId;
        this.noticeHit = noticeHit;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getNoticeId() {
        return noticeId;
    }

    public void setNoticeId(int noticeId) {
        this.noticeId = noticeId;
    }

    public String getNoticeTitle() {
        return noticeTitle;
    }

    public void setNoticeTitle(String noticeTitle) {
        this.noticeTitle = noticeTitle;
    }

    public String getNoticeContent() {
        return noticeContent;
    }

    public void setNoticeContent(String noticeContent) {
        this.noticeContent = noticeContent;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public int getNoticeHit() {
        return noticeHit;
    }

    public void setNoticeHit(int noticeHit) {
        this.noticeHit = noticeHit;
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
}