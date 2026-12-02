package p304j$.time.format;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.format.i */
/* loaded from: classes2.dex */
public final class C8444i implements InterfaceC8440e {

    /* renamed from: b */
    public static final ConcurrentHashMap f36209b = new ConcurrentHashMap(16, 0.75f, 2);

    /* renamed from: a */
    public final FormatStyle f36210a;

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: o */
    public final boolean mo14288o(C8461z c8461z, StringBuilder sb) {
        m14295a(c8461z.f36273b.f36176b, AbstractC8385a.m14027M(c8461z.f36272a)).m14279c().mo14288o(c8461z, sb);
        return true;
    }

    public C8444i(FormatStyle formatStyle) {
        this.f36210a = formatStyle;
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: q */
    public final int mo14289q(C8458w c8458w, CharSequence charSequence, int i8) {
        return m14295a(c8458w.f36263a.f36176b, c8458w.m14332d()).m14279c().mo14289q(c8458w, charSequence, i8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final DateTimeFormatter m14295a(Locale locale, InterfaceC8409k interfaceC8409k) {
        String mo14221n = interfaceC8409k.mo14221n();
        String locale2 = locale.toString();
        StringBuilder sb = new StringBuilder();
        sb.append(mo14221n);
        sb.append("|");
        sb.append(locale2);
        sb.append("|");
        FormatStyle formatStyle = this.f36210a;
        sb.append(formatStyle);
        sb.append((Object) null);
        String sb2 = sb.toString();
        ConcurrentHashMap concurrentHashMap = f36209b;
        DateTimeFormatter dateTimeFormatter = (DateTimeFormatter) concurrentHashMap.get(sb2);
        if (dateTimeFormatter != null) {
            return dateTimeFormatter;
        }
        DateFormat dateInstance = DateFormat.getDateInstance(formatStyle.ordinal(), locale);
        if (dateInstance instanceof SimpleDateFormat) {
            String pattern = ((SimpleDateFormat) dateInstance).toPattern();
            if (pattern == null) {
                pattern = null;
            } else {
                int i8 = 0;
                boolean z8 = pattern.indexOf(66) != -1;
                boolean z9 = pattern.indexOf(98) != -1;
                if (z8 || z9) {
                    StringBuilder sb3 = new StringBuilder(pattern.length());
                    char c6 = ' ';
                    while (i8 < pattern.length()) {
                        char charAt = pattern.charAt(i8);
                        if (charAt != ' ') {
                            if (charAt != 'B' && charAt != 'b') {
                                sb3.append(charAt);
                            }
                        } else if (i8 == 0 || (c6 != 'B' && c6 != 'b')) {
                            sb3.append(charAt);
                        }
                        i8++;
                        c6 = charAt;
                    }
                    int length = sb3.length() - 1;
                    if (length >= 0 && sb3.charAt(length) == ' ') {
                        sb3.deleteCharAt(length);
                    }
                    pattern = sb3.toString();
                }
            }
            C8457v c8457v = new C8457v();
            c8457v.m14318h(pattern);
            DateTimeFormatter m14328r = c8457v.m14328r(locale, EnumC8433F.SMART, null);
            DateTimeFormatter dateTimeFormatter2 = (DateTimeFormatter) concurrentHashMap.putIfAbsent(sb2, m14328r);
            return dateTimeFormatter2 != null ? dateTimeFormatter2 : m14328r;
        }
        throw new UnsupportedOperationException("Can't determine pattern from " + dateInstance);
    }

    public final String toString() {
        return "Localized(" + this.f36210a + "," + ((Object) "") + ")";
    }
}
