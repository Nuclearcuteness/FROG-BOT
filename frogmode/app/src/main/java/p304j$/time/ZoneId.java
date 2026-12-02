package p304j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.TemporalAccessor;
import p304j$.time.zone.C8502f;
import p304j$.util.Objects;

/* loaded from: classes2.dex */
public abstract class ZoneId implements Serializable {

    /* renamed from: a */
    public static final Map f36085a;
    private static final long serialVersionUID = 8352817235686L;

    /* renamed from: T */
    public abstract C8502f mo14179T();

    /* renamed from: X */
    public abstract void mo14180X(ObjectOutput objectOutput);

    /* renamed from: n */
    public abstract String mo14181n();

    static {
        Map.Entry[] entryArr = {AbstractC8385a.m14030P("ACT", "Australia/Darwin"), AbstractC8385a.m14030P("AET", "Australia/Sydney"), AbstractC8385a.m14030P("AGT", "America/Argentina/Buenos_Aires"), AbstractC8385a.m14030P("ART", "Africa/Cairo"), AbstractC8385a.m14030P("AST", "America/Anchorage"), AbstractC8385a.m14030P("BET", "America/Sao_Paulo"), AbstractC8385a.m14030P("BST", "Asia/Dhaka"), AbstractC8385a.m14030P("CAT", "Africa/Harare"), AbstractC8385a.m14030P("CNT", "America/St_Johns"), AbstractC8385a.m14030P("CST", "America/Chicago"), AbstractC8385a.m14030P("CTT", "Asia/Shanghai"), AbstractC8385a.m14030P("EAT", "Africa/Addis_Ababa"), AbstractC8385a.m14030P("ECT", "Europe/Paris"), AbstractC8385a.m14030P("IET", "America/Indiana/Indianapolis"), AbstractC8385a.m14030P("IST", "Asia/Kolkata"), AbstractC8385a.m14030P("JST", "Asia/Tokyo"), AbstractC8385a.m14030P("MIT", "Pacific/Apia"), AbstractC8385a.m14030P("NET", "Asia/Yerevan"), AbstractC8385a.m14030P("NST", "Pacific/Auckland"), AbstractC8385a.m14030P("PLT", "Asia/Karachi"), AbstractC8385a.m14030P("PNT", "America/Phoenix"), AbstractC8385a.m14030P("PRT", "America/Puerto_Rico"), AbstractC8385a.m14030P("PST", "America/Los_Angeles"), AbstractC8385a.m14030P("SST", "Pacific/Guadalcanal"), AbstractC8385a.m14030P("VST", "Asia/Ho_Chi_Minh"), AbstractC8385a.m14030P("EST", "-05:00"), AbstractC8385a.m14030P("MST", "-07:00"), AbstractC8385a.m14030P("HST", "-10:00")};
        HashMap hashMap = new HashMap(28);
        for (int i8 = 0; i8 < 28; i8++) {
            Map.Entry entry = entryArr[i8];
            Object requireNonNull = Objects.requireNonNull(entry.getKey());
            if (hashMap.put(requireNonNull, Objects.requireNonNull(entry.getValue())) != null) {
                throw new IllegalArgumentException("duplicate key: " + requireNonNull);
            }
        }
        f36085a = Collections.unmodifiableMap(hashMap);
    }

    public static ZoneId systemDefault() {
        String id = TimeZone.getDefault().getID();
        Objects.m14410a(id, "zoneId");
        Map map = f36085a;
        Objects.m14410a(map, "aliasMap");
        String str = (String) map.get(id);
        if (str != null) {
            id = str;
        }
        return m14178of(id);
    }

    /* renamed from: of */
    public static ZoneId m14178of(String str) {
        return m14175U(str, true);
    }

    /* renamed from: V */
    public static ZoneId m14176V(String str, ZoneOffset zoneOffset) {
        Objects.m14410a(str, "prefix");
        Objects.m14410a(zoneOffset, "offset");
        if (str.isEmpty()) {
            return zoneOffset;
        }
        if (!str.equals("GMT") && !str.equals("UTC") && !str.equals("UT")) {
            throw new IllegalArgumentException("prefix should be GMT, UTC or UT, is: ".concat(str));
        }
        if (zoneOffset.f36090b != 0) {
            str = str.concat(zoneOffset.f36091c);
        }
        return new C8475t(str, new C8502f(zoneOffset));
    }

    /* renamed from: U */
    public static ZoneId m14175U(String str, boolean z8) {
        Objects.m14410a(str, "zoneId");
        if (str.length() <= 1 || str.startsWith("+") || str.startsWith("-")) {
            return ZoneOffset.m14183Z(str);
        }
        if (str.startsWith("UTC") || str.startsWith("GMT")) {
            return m14177W(str, 3, z8);
        }
        if (str.startsWith("UT")) {
            return m14177W(str, 2, z8);
        }
        return C8475t.m14344Y(str, z8);
    }

    /* renamed from: W */
    public static ZoneId m14177W(String str, int i8, boolean z8) {
        String substring = str.substring(0, i8);
        if (str.length() == i8) {
            return m14176V(substring, ZoneOffset.UTC);
        }
        if (str.charAt(i8) != '+' && str.charAt(i8) != '-') {
            return C8475t.m14344Y(str, z8);
        }
        try {
            ZoneOffset m14183Z = ZoneOffset.m14183Z(str.substring(i8));
            if (m14183Z == ZoneOffset.UTC) {
                return m14176V(substring, m14183Z);
            }
            return m14176V(substring, m14183Z);
        } catch (C8388b e3) {
            throw new C8388b("Invalid ID for offset-based ZoneId: ".concat(str), e3);
        }
    }

    /* renamed from: S */
    public static ZoneId m14174S(TemporalAccessor temporalAccessor) {
        ZoneId zoneId = (ZoneId) temporalAccessor.mo14081w(AbstractC8491p.f36336e);
        if (zoneId != null) {
            return zoneId;
        }
        throw new C8388b("Unable to obtain ZoneId from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    public ZoneId() {
        if (getClass() != ZoneOffset.class && getClass() != C8475t.class) {
            throw new AssertionError("Invalid subclass");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZoneId) {
            return mo14181n().equals(((ZoneId) obj).mo14181n());
        }
        return false;
    }

    public int hashCode() {
        return mo14181n().hashCode();
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public String toString() {
        return mo14181n();
    }

    private Object writeReplace() {
        return new C8472q((byte) 7, this);
    }
}
