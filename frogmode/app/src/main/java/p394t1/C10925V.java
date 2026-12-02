package p394t1;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p008B.C0194G0;
import p008B.RunnableC0221b0;
import p055G2.AbstractC1202I;
import p317k2.C8991t;

/* renamed from: t1.V */
/* loaded from: classes.dex */
public final class C10925V extends WindowInsetsAnimation$Callback {

    /* renamed from: a */
    public final RunnableC0221b0 f46526a;

    /* renamed from: b */
    public ArrayList f46527b;

    /* renamed from: c */
    public final HashMap f46528c;

    public C10925V(RunnableC0221b0 runnableC0221b0) {
        super(runnableC0221b0.f770n);
        this.f46528c = new HashMap();
        this.f46526a = runnableC0221b0;
    }

    /* renamed from: a */
    public final C10928Y m17791a(WindowInsetsAnimation windowInsetsAnimation) {
        C10928Y c10928y = (C10928Y) this.f46528c.get(windowInsetsAnimation);
        if (c10928y == null) {
            c10928y = new C10928Y(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                c10928y.f46533a = new C10926W(windowInsetsAnimation);
            }
            this.f46528c.put(windowInsetsAnimation, c10928y);
        }
        return c10928y;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f46526a.m554b(m17791a(windowInsetsAnimation));
        this.f46528c.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        RunnableC0221b0 runnableC0221b0 = this.f46526a;
        m17791a(windowInsetsAnimation);
        runnableC0221b0.f772p = true;
        runnableC0221b0.f773q = true;
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        float fraction;
        ArrayList arrayList = this.f46527b;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f46527b = arrayList2;
            Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation m2466l = AbstractC1202I.m2466l(list.get(size));
            C10928Y m17791a = m17791a(m2466l);
            fraction = m2466l.getFraction();
            m17791a.f46533a.mo17794c(fraction);
            this.f46527b.add(m17791a);
        }
        RunnableC0221b0 runnableC0221b0 = this.f46526a;
        C10955m0 m17875c = C10955m0.m17875c(null, windowInsets);
        C0194G0 c0194g0 = runnableC0221b0.f771o;
        C0194G0.m490a(c0194g0, m17875c);
        if (c0194g0.f684t) {
            m17875c = C10955m0.f46589b;
        }
        return m17875c.m17876b();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        RunnableC0221b0 runnableC0221b0 = this.f46526a;
        m17791a(windowInsetsAnimation);
        C8991t m15086H = C8991t.m15086H(bounds);
        runnableC0221b0.f772p = false;
        return m15086H.m15092G();
    }
}
