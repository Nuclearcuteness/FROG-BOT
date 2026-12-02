package p358p;

import android.content.Context;
import android.view.View;
import com.frogmode.skeleton.R;
import org.chromium.net.C10375b;
import p349o.AbstractC10325u;
import p349o.C10327w;
import p349o.MenuC10317m;
import p349o.SubMenuC10304F;

/* renamed from: p.f */
/* loaded from: classes3.dex */
public final class C10445f extends C10327w {

    /* renamed from: l */
    public final /* synthetic */ int f44440l = 0;

    /* renamed from: m */
    public final /* synthetic */ C10457j f44441m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10445f(C10457j c10457j, Context context, MenuC10317m menuC10317m, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, menuC10317m, true);
        this.f44441m = c10457j;
        this.f44121f = 8388613;
        C10375b c10375b = c10457j.f44490I;
        this.f44123h = c10375b;
        AbstractC10325u abstractC10325u = this.f44124i;
        if (abstractC10325u != null) {
            abstractC10325u.mo16426g(c10375b);
        }
    }

    @Override // p349o.C10327w
    /* renamed from: c */
    public final void mo16520c() {
        switch (this.f44440l) {
            case 0:
                C10457j c10457j = this.f44441m;
                c10457j.f44487F = null;
                c10457j.getClass();
                super.mo16520c();
                break;
            default:
                C10457j c10457j2 = this.f44441m;
                MenuC10317m menuC10317m = c10457j2.f44493o;
                if (menuC10317m != null) {
                    menuC10317m.m16499c(true);
                }
                c10457j2.f44486E = null;
                super.mo16520c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10445f(C10457j c10457j, Context context, SubMenuC10304F subMenuC10304F, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, subMenuC10304F, false);
        this.f44441m = c10457j;
        if ((subMenuC10304F.f43981A.f44101x & 32) != 32) {
            View view2 = c10457j.f44499u;
            this.f44120e = view2 == null ? (View) c10457j.f44498t : view2;
        }
        C10375b c10375b = c10457j.f44490I;
        this.f44123h = c10375b;
        AbstractC10325u abstractC10325u = this.f44124i;
        if (abstractC10325u != null) {
            abstractC10325u.mo16426g(c10375b);
        }
    }
}
