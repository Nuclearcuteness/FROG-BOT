package p419w3;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import p038E3.AbstractC0762X;
import p038E3.AbstractC0797z;
import p038E3.C0748I;
import p172U1.InterfaceC4684e0;

/* renamed from: w3.n */
/* loaded from: classes3.dex */
public final class C11755n extends AbstractC0797z {

    /* renamed from: c */
    public final String[] f49760c;

    /* renamed from: d */
    public final String[] f49761d;

    /* renamed from: e */
    public final Drawable[] f49762e;

    /* renamed from: f */
    public final /* synthetic */ C11760s f49763f;

    public C11755n(C11760s c11760s, String[] strArr, Drawable[] drawableArr) {
        this.f49763f = c11760s;
        this.f49760c = strArr;
        this.f49761d = new String[strArr.length];
        this.f49762e = drawableArr;
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: a */
    public final int mo1827a() {
        return this.f49760c.length;
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: c */
    public final void mo1829c(AbstractC0762X abstractC0762X, int i8) {
        C11754m c11754m = (C11754m) abstractC0762X;
        boolean m18975f = m18975f(i8);
        View view = c11754m.f2660a;
        if (m18975f) {
            view.setLayoutParams(new C0748I(-1, -2));
        } else {
            view.setLayoutParams(new C0748I(0, 0));
        }
        c11754m.f49756t.setText(this.f49760c[i8]);
        String str = this.f49761d[i8];
        TextView textView = c11754m.f49757u;
        if (str == null) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
        }
        Drawable drawable = this.f49762e[i8];
        ImageView imageView = c11754m.f49758v;
        if (drawable == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageDrawable(drawable);
        }
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: d */
    public final AbstractC0762X mo1830d(ViewGroup viewGroup, int i8) {
        C11760s c11760s = this.f49763f;
        return new C11754m(c11760s, LayoutInflater.from(c11760s.getContext()).inflate(R.layout.exo_styled_settings_list_item, viewGroup, false));
    }

    /* renamed from: f */
    public final boolean m18975f(int i8) {
        C11760s c11760s = this.f49763f;
        InterfaceC4684e0 interfaceC4684e0 = c11760s.f49777B0;
        if (interfaceC4684e0 == null) {
            return false;
        }
        if (i8 == 0) {
            return interfaceC4684e0.mo5680Q0(13);
        }
        if (i8 != 1) {
            return true;
        }
        return interfaceC4684e0.mo5680Q0(30) && c11760s.f49777B0.mo5680Q0(29);
    }
}
