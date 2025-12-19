import java.util.*;

//  GraphicElement
interface Elem {
    Elem copy();
    void show();
}



// Сложный объект WebPageTemplat)
class WebPage implements Elem {
    private String t;    // Title
    private String th;   // Theme
    private List<String> lyrs = new ArrayList<>(); // Layers
    private String f;    // Font

    public WebPage(String t, String th, String f) {
        this.t = t;
        this.th = th;
        this.f = f;
        System.out.println(">> Тяжелая загрузка шаблона: " + t);
    }



    //  конструктор для копии
    private WebPage(WebPage target) {
        if (target != null) {
            this.t = target.t;
            this.th = target.th;
            this.f = target.f;
            this.lyrs = new ArrayList<>(target.lyrs); // Глубокая копия
        }
    }


    public void setT(String t) { this.t = t; }

    @Override
    public Elem copy() { return new WebPage(this); }
    @Override
    public void show() {
        System.out.println("Страница: " + t + " | Тема: " + th + " | Слои: " + lyrs);
    }
}



// Менеджер Прототипов
class DesignRegistry {
    private Map<String, Elem> cache = new HashMap<>();

    public void addPrototype(String key, Elem obj) {
        cache.put(key, obj);
    }

    // выдаем сразу клона, а не оригинал
    public Elem get(String key) {
        Elem prototype = cache.get(key);
        return (prototype != null) ? prototype.copy() : null;
    }
}

public class Main {
    public static void main(String[] args) {
        DesignRegistry registry = new DesignRegistry();

        //  Один раз создаем и сохраняем шаблоны в реестр
        WebPage landing = new WebPage("Landing_Base", "Dark", "Arial");
        registry.addPrototype("L", landing);
        WebPage blog = new WebPage("Blog_Base", "Light", "Serif");
        registry.addPrototype("B", blog);

        System.out.println(" Реестр готов \n");





        //   работаем через реестр (как реальный юзер)
        // Нам не надо знать, как они создавались, просто просим   копию
        WebPage userPage = (WebPage) registry.get("L");
        userPage.setT("Сайт Кофейни");
        WebPage anotherPage = (WebPage) registry.get("L");
        anotherPage.setT("Магазин Цветов");
        userPage.show();
        anotherPage.show();
    }
}

// структурa:
//Интерфейс Elem: Это наша "розетка". Она гарантирует, что любой объект в нашей системе (будь то страница, кнопка или картинка) будет иметь метод copy().
//Map в Registry: Это очень удобно. Мы по короткой строке-ключу ("L", "B") получаем готовый сложный объект.
//Инкапсуляция: В main мы теперь вообще не видим, как создаются объекты. Мы просто ими пользуемся.