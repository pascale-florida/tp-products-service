package ga.esiitech.products_service.dto;

import org.springframework.data.domain.Page;

import java.util.List;

public class PageDTO<T> {

    private int number;
    private int size;
    private int numberOfElements;
    private long totalElements;
    private int totalPages;
    private boolean first;
    private boolean last;
    private List<T> content;

    public PageDTO(Page<?> page, List<T> content) {
        this.number = page.getNumber();
        this.size = page.getSize();
        this.numberOfElements = page.getNumberOfElements();
        this.totalElements = page.getTotalElements();
        this.totalPages = page.getTotalPages();
        this.first = page.isFirst();
        this.last = page.isLast();
        this.content = content;
    }

    // Les getters sont indispensables : Jackson les utilise pour fabriquer le JSON.
    public int getNumber() { return number; }
    public int getSize() { return size; }
    public int getNumberOfElements() { return numberOfElements; }
    public long getTotalElements() { return totalElements; }
    public int getTotalPages() { return totalPages; }
    public boolean isFirst() { return first; }
    public boolean isLast() { return last; }
    public List<T> getContent() { return content; }
}
