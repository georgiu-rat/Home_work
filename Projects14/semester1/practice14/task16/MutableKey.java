package semester1.practice14.task16;
import java.util.Objects;
public class MutableKey {
    private String code;
    public MutableKey(String code) {this.code = code;}
    public void setCode(String code) {this.code = code;}
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MutableKey that = (MutableKey) o;
        return Objects.equals(code, that.code);}
    @Override
    public int hashCode() {return Objects.hash(code);}
    @Override
    public String toString() {return "MutableKey{" + code + "}";}}
