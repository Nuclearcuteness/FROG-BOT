package p304j$.time.temporal;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Locale;
import p304j$.time.DayOfWeek;
import p304j$.util.Objects;
import p304j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class WeekFields implements Serializable {

    /* renamed from: g */
    public static final ConcurrentHashMap f36305g = new ConcurrentHashMap(4, 0.75f, 2);

    /* renamed from: h */
    public static final EnumC8483h f36306h;
    private static final long serialVersionUID = -1177360819670808121L;

    /* renamed from: a */
    public final DayOfWeek f36307a;

    /* renamed from: b */
    public final int f36308b;

    /* renamed from: c */
    public final transient C8495t f36309c;

    /* renamed from: d */
    public final transient C8495t f36310d;

    /* renamed from: e */
    public final transient C8495t f36311e;

    /* renamed from: f */
    public final transient C8495t f36312f;

    static {
        new WeekFields(DayOfWeek.MONDAY, 4);
        m14346a(DayOfWeek.SUNDAY, 1);
        f36306h = AbstractC8484i.f36324d;
    }

    /* renamed from: of */
    public static WeekFields m14347of(Locale locale) {
        Objects.m14410a(locale, "locale");
        return m14346a(DayOfWeek.SUNDAY.plus(r4.getFirstDayOfWeek() - 1), Calendar.getInstance(new Locale(locale.getLanguage(), locale.getCountry())).getMinimalDaysInFirstWeek());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static WeekFields m14346a(DayOfWeek dayOfWeek, int i8) {
        String str = dayOfWeek.toString() + i8;
        ConcurrentHashMap concurrentHashMap = f36305g;
        WeekFields weekFields = (WeekFields) concurrentHashMap.get(str);
        if (weekFields != null) {
            return weekFields;
        }
        concurrentHashMap.putIfAbsent(str, new WeekFields(dayOfWeek, i8));
        return (WeekFields) concurrentHashMap.get(str);
    }

    public WeekFields(DayOfWeek dayOfWeek, int i8) {
        ChronoUnit chronoUnit = ChronoUnit.DAYS;
        ChronoUnit chronoUnit2 = ChronoUnit.WEEKS;
        this.f36309c = new C8495t("DayOfWeek", this, chronoUnit, chronoUnit2, C8495t.f36343f);
        this.f36310d = new C8495t("WeekOfMonth", this, chronoUnit2, ChronoUnit.MONTHS, C8495t.f36344g);
        EnumC8483h enumC8483h = AbstractC8484i.f36324d;
        this.f36311e = new C8495t("WeekOfWeekBasedYear", this, chronoUnit2, enumC8483h, C8495t.f36346i);
        this.f36312f = new C8495t("WeekBasedYear", this, enumC8483h, ChronoUnit.FOREVER, EnumC8476a.YEAR.f36315b);
        Objects.m14410a(dayOfWeek, "firstDayOfWeek");
        if (i8 < 1 || i8 > 7) {
            throw new IllegalArgumentException("Minimal number of days is invalid");
        }
        this.f36307a = dayOfWeek;
        this.f36308b = i8;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        if (this.f36307a == null) {
            throw new InvalidObjectException("firstDayOfWeek is null");
        }
        int i8 = this.f36308b;
        if (i8 < 1 || i8 > 7) {
            throw new InvalidObjectException("Minimal number of days is invalid");
        }
    }

    private Object readResolve() {
        try {
            return m14346a(this.f36307a, this.f36308b);
        } catch (IllegalArgumentException e3) {
            throw new InvalidObjectException("Invalid serialized WeekFields: " + e3.getMessage());
        }
    }

    public DayOfWeek getFirstDayOfWeek() {
        return this.f36307a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WeekFields) && hashCode() == obj.hashCode();
    }

    public final int hashCode() {
        return (this.f36307a.ordinal() * 7) + this.f36308b;
    }

    public final String toString() {
        return "WeekFields[" + this.f36307a + "," + this.f36308b + "]";
    }
}
