package p280g3;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import p029D2.C0562c;
import p190W1.C5214b;

/* renamed from: g3.d */
/* loaded from: classes3.dex */
public final class C7479d {

    /* renamed from: c */
    public static final C0562c f30825c = new C0562c(15);

    /* renamed from: a */
    public final C5214b f30826a;

    /* renamed from: b */
    public final int f30827b;

    public C7479d(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment, float f8, int i8, float f9, int i9, boolean z8, int i10, int i11) {
        boolean z9;
        int i12;
        if (z8) {
            i12 = i10;
            z9 = true;
        } else {
            z9 = false;
            i12 = -16777216;
        }
        this.f30826a = new C5214b(spannableStringBuilder, alignment, null, null, f8, 0, i8, f9, i9, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, z9, i12, Integer.MIN_VALUE, 0.0f, 0);
        this.f30827b = i11;
    }
}
