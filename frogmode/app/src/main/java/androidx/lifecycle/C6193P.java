package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p070I0.C1525A0;
import p073I3.InterfaceC1759e;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p322k7.C9528m0;
import p322k7.InterfaceC9495S;

/* renamed from: androidx.lifecycle.P */
/* loaded from: classes.dex */
public final class C6193P {

    /* renamed from: f */
    public static final Class[] f24823f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a */
    public final LinkedHashMap f24824a;

    /* renamed from: b */
    public final LinkedHashMap f24825b;

    /* renamed from: c */
    public final LinkedHashMap f24826c;

    /* renamed from: d */
    public final LinkedHashMap f24827d;

    /* renamed from: e */
    public final InterfaceC1759e f24828e;

    public C6193P(HashMap hashMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f24824a = linkedHashMap;
        this.f24825b = new LinkedHashMap();
        this.f24826c = new LinkedHashMap();
        this.f24827d = new LinkedHashMap();
        this.f24828e = new C1525A0(3, this);
        linkedHashMap.putAll(hashMap);
    }

    /* renamed from: a */
    public static Bundle m10569a(C6193P c6193p) {
        AbstractC5444k.m9028h(c6193p, "this$0");
        for (Map.Entry entry : AbstractC1125G.m2233l0(c6193p.f24825b).entrySet()) {
            c6193p.m10570b(((InterfaceC1759e) entry.getValue()).mo3269a(), (String) entry.getKey());
        }
        LinkedHashMap linkedHashMap = c6193p.f24824a;
        Set<String> keySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : keySet) {
            arrayList.add(str);
            arrayList2.add(linkedHashMap.get(str));
        }
        return AbstractC8970b.m15023h(new C0911j("keys", arrayList), new C0911j("values", arrayList2));
    }

    /* renamed from: b */
    public final void m10570b(Object obj, String str) {
        AbstractC5444k.m9028h(str, "key");
        if (obj != null) {
            Class[] clsArr = f24823f;
            for (int i8 = 0; i8 < 29; i8++) {
                Class cls = clsArr[i8];
                AbstractC5444k.m9025e(cls);
                if (!cls.isInstance(obj)) {
                }
            }
            throw new IllegalArgumentException("Can't put value with type " + obj.getClass() + " into saved state");
        }
        Object obj2 = this.f24826c.get(str);
        C6180C c6180c = obj2 instanceof C6180C ? (C6180C) obj2 : null;
        if (c6180c != null) {
            c6180c.m10563d(obj);
        } else {
            this.f24824a.put(str, obj);
        }
        InterfaceC9495S interfaceC9495S = (InterfaceC9495S) this.f24827d.get(str);
        if (interfaceC9495S == null) {
            return;
        }
        ((C9528m0) interfaceC9495S).m15772i(obj);
    }

    public C6193P() {
        this.f24824a = new LinkedHashMap();
        this.f24825b = new LinkedHashMap();
        this.f24826c = new LinkedHashMap();
        this.f24827d = new LinkedHashMap();
        this.f24828e = new C1525A0(3, this);
    }
}
