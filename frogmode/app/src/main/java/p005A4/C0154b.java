package p005A4;

import p008B.AbstractC0203L;
import p041E6.C0914m;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p304j$.time.LocalDate;
import p304j$.time.format.DateTimeFormatter;
import p333m0.AbstractC10102f;
import p423w7.C11862s;

/* renamed from: A4.b */
/* loaded from: classes3.dex */
public final class C0154b {

    /* renamed from: a */
    public static final C11862s f562a = AbstractC10102f.m16041H(new C0153a(0));

    /* renamed from: a */
    public static C0162j m370a(String str) {
        Object m7903z;
        if (AbstractC7049p.m12354c1(str)) {
            AbstractC3656a.m6785J(EnumC3170a.f11371G0, new Object[0], "The chosen file is empty.", null, null, 12);
            throw null;
        }
        try {
            m7903z = (C0162j) f562a.m19038b(str, C0162j.Companion.serializer());
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            AbstractC3656a.m6785J(EnumC3170a.f11371G0, new Object[0], "The chosen file is not the JSON a Frog Anime backup is written as.", m1988a, null, 8);
            throw null;
        }
        C0162j c0162j = (C0162j) m7903z;
        if (!AbstractC5444k.m9023c(c0162j.f573a, "anilili-backup")) {
            AbstractC3656a.m6785J(EnumC3170a.f11371G0, new Object[0], AbstractC5147m.m8448s(new StringBuilder("The chosen file declares itself as \""), c0162j.f573a, "\" rather than anilili-backup."), null, null, 12);
            throw null;
        }
        int i8 = c0162j.f574b;
        if (i8 <= 1) {
            return c0162j;
        }
        AbstractC3656a.m6785J(EnumC3170a.f11371G0, new Object[0], AbstractC0203L.m513n("That backup was written by a newer version of Frog Anime (format v", i8, "). Update the app, then restore it."), null, null, 12);
        throw null;
    }

    /* renamed from: b */
    public static String m371b() {
        LocalDate now = LocalDate.now();
        AbstractC5444k.m9028h(now, "date");
        return AbstractC5147m.m8443n("Frog Anime-backup-", now.format(DateTimeFormatter.BASIC_ISO_DATE), ".json");
    }
}
