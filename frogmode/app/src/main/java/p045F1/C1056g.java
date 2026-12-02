package p045F1;

import android.text.InputFilter;
import android.widget.TextView;
import p028D1.C0539k;
import p085J7.AbstractC1965l;

/* renamed from: F1.g */
/* loaded from: classes3.dex */
public final class C1056g extends AbstractC1965l {

    /* renamed from: l */
    public final C1055f f3733l;

    public C1056g(TextView textView) {
        this.f3733l = new C1055f(textView);
    }

    @Override // p085J7.AbstractC1965l
    /* renamed from: I */
    public final void mo2136I(boolean z8) {
        if (C0539k.m1336c()) {
            this.f3733l.mo2136I(z8);
        }
    }

    @Override // p085J7.AbstractC1965l
    /* renamed from: J */
    public final void mo2137J(boolean z8) {
        boolean m1336c = C0539k.m1336c();
        C1055f c1055f = this.f3733l;
        if (m1336c) {
            c1055f.mo2137J(z8);
        } else {
            c1055f.f3732n = z8;
        }
    }

    @Override // p085J7.AbstractC1965l
    /* renamed from: t */
    public final InputFilter[] mo2139t(InputFilter[] inputFilterArr) {
        return !C0539k.m1336c() ? inputFilterArr : this.f3733l.mo2139t(inputFilterArr);
    }
}
