package p169T7;

import java.util.regex.Pattern;
import p020C2.C0445e;
import p199X1.C5641x;
import p391s6.C10896g;

/* renamed from: T7.b */
/* loaded from: classes3.dex */
public final class C4585b extends C4586c {

    /* renamed from: d */
    public static final Pattern f17790d = Pattern.compile("");

    /* renamed from: c */
    public final C10896g f17791c;

    public C4585b(C10896g c10896g) {
        super(f17790d);
        this.f17791c = c10896g;
    }

    @Override // p169T7.C4586c
    /* renamed from: b */
    public final C0445e mo7621b(String str) {
        return new C0445e(26, new C5641x(this.f17791c, str));
    }

    @Override // p169T7.C4586c
    public final String toString() {
        return this.f17791c.f46325m;
    }
}
