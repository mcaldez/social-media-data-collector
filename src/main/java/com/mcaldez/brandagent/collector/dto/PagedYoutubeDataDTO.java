package com.mcaldez.brandagent.collector.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(name = "PagedYoutubeDataDTO", description = "Paginated response of YouTube channel data")
public class PagedYoutubeDataDTO {

    @Schema(description = "List of YouTube channel data in the current page",
            required = true)
    private List<YoutubeDataDTO> content;

    @Schema(description = "Total number of YouTube channels available",
            example = "150")
    private long total;

    @Schema(description = "Total number of pages available",
            example = "15")
    private int totalPages;

    @Schema(description = "Current page number (0-based index)",
            example = "0")
    private int currentPage;

    public PagedYoutubeDataDTO(List<YoutubeDataDTO> content, long total, int totalPages, int currentPage) {
        this.content = content;
        this.total = total;
        this.totalPages = totalPages;
        this.currentPage = currentPage;
    }

    public List<YoutubeDataDTO> getContent() {
        return content;
    }

    public void setContent(List<YoutubeDataDTO> content) {
        this.content = content;
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }
}
