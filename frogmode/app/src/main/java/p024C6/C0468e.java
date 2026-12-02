package p024C6;

import java.util.regex.Pattern;

/* renamed from: C6.e */
/* loaded from: classes3.dex */
public final class C0468e {

    /* renamed from: d */
    public static final Pattern f1639d = Pattern.compile("[0-9]*");

    /* renamed from: e */
    public static final Pattern f1640e = Pattern.compile("[A-Z0-9 $%*+./:-]*");

    /* renamed from: a */
    public final EnumC0467d f1641a;

    /* renamed from: b */
    public final int f1642b;

    /* renamed from: c */
    public final C0464a f1643c;

    public C0468e(EnumC0467d enumC0467d, int i8, C0464a c0464a) {
        this.f1641a = enumC0467d;
        if (i8 < 0) {
            throw new IllegalArgumentException("Invalid value");
        }
        this.f1642b = i8;
        this.f1643c = c0464a.clone();
    }
}
