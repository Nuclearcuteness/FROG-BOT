package p154S;

import android.content.Context;
import android.view.ViewGroup;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p050F6.AbstractC1148q;
import p195W6.AbstractC5444k;
import p247c4.C6496e;

/* renamed from: S.r */
/* loaded from: classes.dex */
public final class C4025r extends ViewGroup {

    /* renamed from: m */
    public final int f14779m;

    /* renamed from: n */
    public final ArrayList f14780n;

    /* renamed from: o */
    public final ArrayList f14781o;

    /* renamed from: p */
    public final C6496e f14782p;

    /* renamed from: q */
    public int f14783q;

    public C4025r(Context context) {
        super(context);
        this.f14779m = 5;
        ArrayList arrayList = new ArrayList();
        this.f14780n = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f14781o = arrayList2;
        this.f14782p = new C6496e(6);
        setClipChildren(false);
        C4027t c4027t = new C4027t(context);
        addView(c4027t);
        arrayList.add(c4027t);
        arrayList2.add(c4027t);
        this.f14783q = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    /* renamed from: a */
    public final C4027t m7199a(InterfaceC4026s interfaceC4026s) {
        C6496e c6496e = this.f14782p;
        C4027t c4027t = (C4027t) ((LinkedHashMap) c6496e.f26225n).get(interfaceC4026s);
        if (c4027t != null) {
            return c4027t;
        }
        ArrayList arrayList = this.f14781o;
        AbstractC5444k.m9028h(arrayList, "<this>");
        C4027t c4027t2 = (C4027t) (arrayList.isEmpty() ? null : arrayList.remove(0));
        LinkedHashMap linkedHashMap = (LinkedHashMap) c6496e.f26225n;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) c6496e.f26226o;
        if (c4027t2 == null) {
            int i8 = this.f14783q;
            ArrayList arrayList2 = this.f14780n;
            if (i8 > AbstractC1148q.m2344g0(arrayList2)) {
                c4027t2 = new C4027t(getContext());
                addView(c4027t2);
                arrayList2.add(c4027t2);
            } else {
                c4027t2 = (C4027t) arrayList2.get(this.f14783q);
                InterfaceC4026s interfaceC4026s2 = (InterfaceC4026s) linkedHashMap2.get(c4027t2);
                if (interfaceC4026s2 != null) {
                    interfaceC4026s2.mo7189Z();
                    C4027t c4027t3 = (C4027t) linkedHashMap.get(interfaceC4026s2);
                    if (c4027t3 != null) {
                    }
                    linkedHashMap.remove(interfaceC4026s2);
                    c4027t2.m7202c();
                }
            }
            int i9 = this.f14783q;
            if (i9 < this.f14779m - 1) {
                this.f14783q = i9 + 1;
            } else {
                this.f14783q = 0;
            }
        }
        linkedHashMap.put(interfaceC4026s, c4027t2);
        linkedHashMap2.put(c4027t2, interfaceC4026s);
        return c4027t2;
    }

    @Override // android.view.View
    public final void onMeasure(int i8, int i9) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
    }
}
