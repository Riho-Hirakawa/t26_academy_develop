package jp.co.metateam.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import jp.co.metateam.library.model.BookMst;
import jp.co.metateam.library.model.BookMstDto;
import jp.co.metateam.library.service.BookMstService;
import lombok.extern.log4j.Log4j2;

/**
 * 書籍関連クラス
 */
@Log4j2
@Controller
public class BookController {
    
    private final BookMstService bookMstService;

    @Autowired
    public BookController(BookMstService bookMstService){
        this.bookMstService = bookMstService;
    }

    @GetMapping("/book/index")
    public String index(Model model) {
        // 書籍を全件取得
        List<BookMstDto> bookMstList = this.bookMstService.findAvailableWithStockCount();
        
        model.addAttribute("bookMstList", bookMstList);

        return "book/index";
    }

    @GetMapping("/book/add")
    public String add(Model model) {
        if (!model.containsAttribute("bookMstDto")) {
            model.addAttribute("bookMstDto", new BookMstDto());
        }

        return "book/add";
    }


     @PostMapping("/book/add")
public String add(@Valid @ModelAttribute BookMstDto bookMstDto,
                  BindingResult result,
                  RedirectAttributes ra,
                  Model model) {

    // ① 入力チェック　エラーがあったら登録画面にもどる
    if (result.hasErrors()) {
        return "book/add";
    }

    // ② DTOをEntityに変換　Serviceに渡すためのEntityを作成
    BookMst bookMst = new BookMst();
    bookMst.setIsbn(bookMstDto.getIsbn());
    bookMst.setTitle(bookMstDto.getTitle());

    // ③ Serviceで重複チェック＋登録
    boolean success = bookMstService.registerBook(bookMst);

    // ④ 重複エラー　あったら登録画面にもどる
    if (!success) {
        result.rejectValue(
            "isbn",
            "duplicate",
            "ISBNが既に登録されています"
        );
        return "book/add";
    }

    
    return "redirect:/book/index";
}
}
