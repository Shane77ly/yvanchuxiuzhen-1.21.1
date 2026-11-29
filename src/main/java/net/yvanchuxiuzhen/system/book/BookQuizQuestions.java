package net.yvanchuxiuzhen.system.book;

import java.util.List;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry.ReloadableTable;

/** 1.18.2 版本 Shengchengtimu 的四十道固定题目；题目顺序即来源随机数 1–40 的编号，支持 /reload 热重载。 */
public final class BookQuizQuestions {
    private static final ReloadableTable<List<BookQuizQuestion>> QUESTIONS = ReloadableContentRegistry.array(
            "content/book/quiz_questions.json", BookQuizQuestion.CODEC, BookQuizQuestions::validate);

    private BookQuizQuestions() {
    }

    static void register() {
    }

    public static BookQuizQuestion get(int id) {
        return id == 0 ? BookQuizQuestion.EMPTY : QUESTIONS.get().get(id - 1);
    }

    public static int count() {
        return QUESTIONS.get().size();
    }

    private static List<BookQuizQuestion> validate(List<BookQuizQuestion> questions) {
        if (questions.size() != 40) {
            throw new IllegalStateException("答题题库应包含四十题，实际为：" + questions.size());
        }
        for (int index = 0; index < questions.size(); index++) {
            if (questions.get(index).id() != index + 1) {
                throw new IllegalStateException("答题编号与题库顺序不符：" + (index + 1));
            }
        }
        return List.copyOf(questions);
    }
}
