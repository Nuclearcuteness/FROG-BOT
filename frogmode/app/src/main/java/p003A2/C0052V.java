package p003A2;

import java.io.IOException;
import p091K4.AbstractC2317X6;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.C7047n;

/* renamed from: A2.V */
/* loaded from: classes3.dex */
public class C0052V extends IOException {
    public /* synthetic */ C0052V(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    public C0052V(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
    }

    public C0052V() {
        super("Provider response exceeded 8388608 bytes");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0052V(int i8, String str) {
        super("Kartoons HTTP " + i8 + " for " + AbstractC7049p.m12376y1('?', str, str));
        AbstractC5444k.m9028h(str, "path");
        C7047n c7047n = AbstractC2317X6.f8381a;
    }
}
