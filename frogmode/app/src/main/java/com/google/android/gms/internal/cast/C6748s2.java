package com.google.android.gms.internal.cast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.cast.s2 */
/* loaded from: classes3.dex */
public final class C6748s2 extends AbstractC6756u2 {

    /* renamed from: c */
    public static final Class f27166c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override // com.google.android.gms.internal.cast.AbstractC6756u2
    /* renamed from: a */
    public final void mo12039a(long j8, Object obj) {
        Object unmodifiableList;
        List list = (List) AbstractC6659W2.m11893g(j8, obj);
        if (list instanceof InterfaceC6744r2) {
            unmodifiableList = ((InterfaceC6744r2) list).mo11874f();
        } else {
            if (f27166c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof InterfaceC6596G2) && (list instanceof InterfaceC6728n2)) {
                AbstractC6666Y1 abstractC6666Y1 = (AbstractC6666Y1) ((InterfaceC6728n2) list);
                boolean z8 = abstractC6666Y1.f26930m;
                if (z8 && z8) {
                    abstractC6666Y1.f26930m = false;
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        AbstractC6659W2.m11897k(j8, obj, unmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.cast.AbstractC6756u2
    /* renamed from: b */
    public final void mo12040b(long j8, Object obj, Object obj2) {
        C6740q2 c6740q2;
        List list = (List) AbstractC6659W2.m11893g(j8, obj2);
        int size = list.size();
        List list2 = (List) AbstractC6659W2.m11893g(j8, obj);
        if (list2.isEmpty()) {
            list2 = list2 instanceof InterfaceC6744r2 ? new C6740q2(size) : ((list2 instanceof InterfaceC6596G2) && (list2 instanceof InterfaceC6728n2)) ? ((InterfaceC6728n2) list2).mo11821r(size) : new ArrayList(size);
            AbstractC6659W2.m11897k(j8, obj, list2);
        } else {
            if (f27166c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                AbstractC6659W2.m11897k(j8, obj, arrayList);
                c6740q2 = arrayList;
            } else if (list2 instanceof C6639R2) {
                C6740q2 c6740q22 = new C6740q2(list2.size() + size);
                c6740q22.addAll(c6740q22.f27162n.size(), (C6639R2) list2);
                AbstractC6659W2.m11897k(j8, obj, c6740q22);
                c6740q2 = c6740q22;
            } else if ((list2 instanceof InterfaceC6596G2) && (list2 instanceof InterfaceC6728n2)) {
                InterfaceC6728n2 interfaceC6728n2 = (InterfaceC6728n2) list2;
                if (!((AbstractC6666Y1) interfaceC6728n2).f26930m) {
                    list2 = interfaceC6728n2.mo11821r(list2.size() + size);
                    AbstractC6659W2.m11897k(j8, obj, list2);
                }
            }
            list2 = c6740q2;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        AbstractC6659W2.m11897k(j8, obj, list);
    }
}
