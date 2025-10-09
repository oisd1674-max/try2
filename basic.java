// Basic.java
// PTA Mandarin Learning App
// Converted from Swift to Java
// Note: Java structs are typically implemented as classes.
// Identifiable is handled via equals/hashCode based on id.
// Mutating methods are public instance methods that modify the object's state.

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Basic {
    private final BasicTypes id;
    private final String meaning;
    private final String mandarin;
    private final String pinyin;
    private boolean isPlaying = false;

    public Basic(BasicTypes id, String meaning, String mandarin, String pinyin) {
        this.id = id;
        this.meaning = meaning;
        this.mandarin = mandarin;
        this.pinyin = pinyin;
    }

    // Getters
    public BasicTypes getId() {
        return id;
    }

    public String getMeaning() {
        return meaning;
    }

    public String getMandarin() {
        return mandarin;
    }

    public String getPinyin() {
        return pinyin;
    }

    public boolean isPlaying() {
        return isPlaying;
    }

    // Equivalent to Swift's mutating togglePlayback()
    public void togglePlayback() {
        this.isPlaying = !this.isPlaying;
    }

    // Equivalent to Swift's mutating setIsPlayback(state:)
    public void setIsPlayback(boolean state) {
        this.isPlaying = state;
    }

    // Implements Identifiable behavior (equality based on id)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Basic basic = (Basic) o;
        return id == basic.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // Equivalent to Swift's static dummyData
    public static List<Basic> getDummyData() {
        List<Basic> dummyData = new ArrayList<>();
        dummyData.add(new Basic(BasicTypes.TIDAK, "Tidak", "不是", "bù shì"));
        dummyData.add(new Basic(BasicTypes.SILA_ULANG, "Sila ulang", "请再重复一遍", "qǐng zài chóngfù yībiàn"));
        dummyData.add(new Basic(BasicTypes.SEKALI_LAGI, "Sekali lagi", "再说一遍 ", "zàishuō yībiàn"));
        dummyData.add(new Basic(BasicTypes.TIDAK_TAHU, "Saya tidak tahu", "我不知道", "wǒ bù zhīdào"));
        dummyData.add(new Basic(BasicTypes.TIDAK_FAHAM, "Saya tidak faham", "我不明白 ", "Wǒ bù míngbái"));
        dummyData.add(new Basic(BasicTypes.PERLAHAN, "Perlahan-lahan", "慢一点", "màn yīdiǎn"));
        dummyData.add(new Basic(BasicTypes.SATU_PERKATAAN, "Perkataan demi perkataan", "逐字的 ", "zhú zì de"));
        dummyData.add(new Basic(BasicTypes.CAKAP_PERLAHAN, "Cakap perlahan-lahan", "清说慢一点", "qīng shuō màn yīdiǎn"));
        dummyData.add(new Basic(BasicTypes.YA_SEDIKIT, "Ya, sedikit", "会, 会说一点", "huì, huì shuō yīdiǎn"));
        dummyData.add(new Basic(BasicTypes.TUTUR_ENG, "Awak boleh bertutur Bahasa Inggeris?", "你会说英语吗", "nǐ huì shuō yīngyǔ ma"));
        dummyData.add(new Basic(BasicTypes.CAKAP_APA, "Apa yang awak cakap?", "你刚才说什么", "nǐ gāngcái shuō shénme"));
        dummyData.add(new Basic(BasicTypes.MAKNA_APA, "Apa maknanya?", "那是什麽意思", "nà shì shénmó yìsi"));
        dummyData.add(new Basic(BasicTypes.FAHAM_KE, "Adakah anda faham?", "你明白吗", "nǐ míngbái ma"));
        return dummyData;
    }
}
