package jp.co.metateam.library.model;

import java.security.Timestamp;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * 書籍マスタDTO
 */
@Getter
@Setter
public class BookMstDto {
    
    private Long id; 


    @NotEmpty(message = "書籍名は必須です")
    @Size(max = 255, message = "書籍名は255文字以内で入力してください")
    private String title;

    
    @NotEmpty(message = "isbnは必須です")
    @Size(min = 13, max = 13, message = "isbnは13桁で入力してください")
    @Pattern(regexp = "\\d+", message = "isbnは数字のみで入力してください")
    private String isbn;
    
    private Timestamp deletedAt;

    private BookMst bookMst;
}
