package p419w3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.frogmode.skeleton.R;
import p038E3.AbstractC0762X;
import p038E3.AbstractC0797z;

/* renamed from: w3.k */
/* loaded from: classes3.dex */
public final class C11752k extends AbstractC0797z {

    /* renamed from: c */
    public final String[] f49752c;

    /* renamed from: d */
    public final float[] f49753d;

    /* renamed from: e */
    public int f49754e;

    /* renamed from: f */
    public final /* synthetic */ C11760s f49755f;

    public C11752k(C11760s c11760s, String[] strArr, float[] fArr) {
        this.f49755f = c11760s;
        this.f49752c = strArr;
        this.f49753d = fArr;
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: a */
    public final int mo1827a() {
        return this.f49752c.length;
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: c */
    public final void mo1829c(AbstractC0762X abstractC0762X, final int i8) {
        C11756o c11756o = (C11756o) abstractC0762X;
        String[] strArr = this.f49752c;
        if (i8 < strArr.length) {
            c11756o.f49764t.setText(strArr[i8]);
        }
        int i9 = this.f49754e;
        View view = c11756o.f49765u;
        View view2 = c11756o.f2660a;
        if (i8 == i9) {
            view2.setSelected(true);
            view.setVisibility(0);
        } else {
            view2.setSelected(false);
            view.setVisibility(4);
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: w3.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                C11752k c11752k = C11752k.this;
                int i10 = c11752k.f49754e;
                int i11 = i8;
                C11760s c11760s = c11752k.f49755f;
                if (i11 != i10) {
                    c11760s.setPlaybackSpeed(c11752k.f49753d[i11]);
                }
                c11760s.f49778C.dismiss();
            }
        });
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: d */
    public final AbstractC0762X mo1830d(ViewGroup viewGroup, int i8) {
        return new C11756o(LayoutInflater.from(this.f49755f.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
    }
}
