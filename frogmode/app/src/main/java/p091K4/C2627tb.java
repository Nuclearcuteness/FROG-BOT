package p091K4;

import java.io.IOException;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: K4.tb */
/* loaded from: classes3.dex */
public final class C2627tb extends IOException {

    /* renamed from: m */
    public final int f9438m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2627tb(int i8, String str) {
        super("Simkl HTTP " + i8 + ": " + AbstractC7049p.m12332D1(200, str));
        AbstractC5444k.m9028h(str, "body");
        this.f9438m = i8;
    }
}
