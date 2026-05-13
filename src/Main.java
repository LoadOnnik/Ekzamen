import java.util.ArrayList;

class Zakaz implements Cloneable {
    private String name_client;
    private ArrayList<String> products;
    private String dostavka;
    private double promo;
    private String pay;

    public Zakaz(String name_client, ArrayList<String> products, String dostavka, double promo, String pay) {
        this.name_client = name_client;
        this.products = new ArrayList<>(products);
        this.dostavka = dostavka;
        this.promo = promo;
        this.pay = pay;
    }

    public void setClientName(String name_client) {
        this.name_client = name_client;
    }

    public void setDelivery(String dostavka) {
        this.dostavka = dostavka;
    }

    public void setDiscount(double promo) {
        this.promo = promo;
    }

    public void setPayment(String pay) {
        this.pay = pay;
    }

    @Override
    public Zakaz clone() {
        return new Zakaz(name_client, products, dostavka, promo, pay);
    }

    public void showOrder() {
        System.out.println("Клиент - " + name_client);
        System.out.println("Товары - " + products);
        System.out.println("Доставка - " + dostavka);
        System.out.println("Скидка - " + promo + "%");
        System.out.println("Оплата - " + pay + "\n");
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<String> veshi = new ArrayList<>();
        veshi.add("Ноутбук");
        veshi.add("Мышка");
        veshi.add("Коврик дял мышки");

        Zakaz originalOrder = new Zakaz(
                "Технодом",
                veshi,
                "Курьер",
                10,
                "Каспи"
        );

        Zakaz copiedOrder = originalOrder.clone();
        copiedOrder.setClientName("Сулпак");
        copiedOrder.setDelivery("Самовывоз");

        System.out.println("Оригинальный заказ:");
        originalOrder.showOrder();

        System.out.println("Скопированный заказ:");
        copiedOrder.showOrder();
    }
}