package p358p;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import p020C2.C0445e;
import p085J7.AbstractC1965l;
import p294i.AbstractC7721a;

/* renamed from: p.w */
/* loaded from: classes3.dex */
public final class C10485w {

    /* renamed from: a */
    public final TextView f44578a;

    /* renamed from: b */
    public final C0445e f44579b;

    public C10485w(TextView textView) {
        this.f44578a = textView;
        this.f44579b = new C0445e(textView);
    }

    /* renamed from: a */
    public final void m16796a(AttributeSet attributeSet, int i8) {
        TypedArray obtainStyledAttributes = this.f44578a.getContext().obtainStyledAttributes(attributeSet, AbstractC7721a.f31575i, i8, 0);
        try {
            boolean z8 = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            m16798c(z8);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: b */
    public final void m16797b(boolean z8) {
        ((AbstractC1965l) this.f44579b.f1553n).mo2136I(z8);
    }

    /* renamed from: c */
    public final void m16798c(boolean z8) {
        ((AbstractC1965l) this.f44579b.f1553n).mo2137J(z8);
    }
}
