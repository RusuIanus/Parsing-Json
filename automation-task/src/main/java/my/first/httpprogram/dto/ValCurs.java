package my.first.httpprogram.dto;

import com.thoughtworks.xstream.annotations.*;
import java.util.List;

@XStreamAlias("ValCurs")
public class ValCurs {

    @XStreamAsAttribute
    private String Date;

    @XStreamAsAttribute
    private String name;

    @XStreamImplicit(itemFieldName = "Valute")
    private List<Valute> valute;

    public String getDate() {
        return Date;
    }

    public void setDate(String date) {
        Date = date;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Valute> getValute() {
        return valute;
    }

    public void setValute(List<Valute> valute) {
        this.valute = valute;
    }
}
