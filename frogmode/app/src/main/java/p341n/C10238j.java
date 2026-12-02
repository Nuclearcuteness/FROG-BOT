package p341n;

import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import p241b7.AbstractC6437i;
import p394t1.C10920P;

/* renamed from: n.j */
/* loaded from: classes3.dex */
public final class C10238j {

    /* renamed from: c */
    public BaseInterpolator f43682c;

    /* renamed from: d */
    public AbstractC6437i f43683d;

    /* renamed from: e */
    public boolean f43684e;

    /* renamed from: b */
    public long f43681b = -1;

    /* renamed from: f */
    public final C10237i f43685f = new C10237i(this);

    /* renamed from: a */
    public final ArrayList f43680a = new ArrayList();

    /* renamed from: a */
    public final void m16348a() {
        if (this.f43684e) {
            ArrayList arrayList = this.f43680a;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                ((C10920P) obj).m17780b();
            }
            this.f43684e = false;
        }
    }

    /* renamed from: b */
    public final void m16349b() {
        View view;
        if (this.f43684e) {
            return;
        }
        ArrayList arrayList = this.f43680a;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C10920P c10920p = (C10920P) obj;
            long j8 = this.f43681b;
            if (j8 >= 0) {
                c10920p.m17781c(j8);
            }
            BaseInterpolator baseInterpolator = this.f43682c;
            if (baseInterpolator != null && (view = (View) c10920p.f46515a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (this.f43683d != null) {
                c10920p.m17782d(this.f43685f);
            }
            View view2 = (View) c10920p.f46515a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f43684e = true;
    }
}
