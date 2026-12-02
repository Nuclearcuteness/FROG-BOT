package com.google.android.gms.internal.cast;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.cast.q2 */
/* loaded from: classes3.dex */
public final class C6740q2 extends AbstractC6666Y1 implements RandomAccess, InterfaceC6744r2 {

    /* renamed from: n */
    public final List f27162n;

    static {
        new C6740q2();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6740q2(int i8) {
        super(true);
        ArrayList arrayList = new ArrayList(i8);
        this.f27162n = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i8, Object obj) {
        m11903a();
        this.f27162n.add(i8, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6666Y1, java.util.AbstractList, java.util.List
    public final boolean addAll(int i8, Collection collection) {
        m11903a();
        if (collection instanceof InterfaceC6744r2) {
            collection = ((InterfaceC6744r2) collection).mo11873e();
        }
        boolean addAll = this.f27162n.addAll(i8, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String get(int i8) {
        String str;
        List list = this.f27162n;
        Object obj = list.get(i8);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof C6680b2)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, AbstractC6732o2.f27140a);
            C6620M2 c6620m2 = AbstractC6667Y2.f26931a;
            int length = bArr.length;
            AbstractC6667Y2.f26931a.getClass();
            if (C6620M2.m11866b(length, bArr)) {
                list.set(i8, str2);
            }
            return str2;
        }
        C6680b2 c6680b2 = (C6680b2) obj;
        Charset charset = AbstractC6732o2.f27140a;
        if (c6680b2.mo11911h() == 0) {
            str = "";
        } else {
            str = new String(c6680b2.f26965n, 0, c6680b2.mo11911h(), charset);
        }
        int mo11911h = c6680b2.mo11911h();
        AbstractC6667Y2.f26931a.getClass();
        if (C6620M2.m11866b(mo11911h, c6680b2.f26965n)) {
            list.set(i8, str);
        }
        return str;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6666Y1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m11903a();
        this.f27162n.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6744r2
    /* renamed from: e */
    public final List mo11873e() {
        return Collections.unmodifiableList(this.f27162n);
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6744r2
    /* renamed from: f */
    public final InterfaceC6744r2 mo11874f() {
        return this.f26930m ? new C6639R2(this) : this;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6744r2
    /* renamed from: g */
    public final Object mo11875g(int i8) {
        return this.f27162n.get(i8);
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6728n2
    /* renamed from: r */
    public final InterfaceC6728n2 mo11821r(int i8) {
        List list = this.f27162n;
        if (i8 < list.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i8);
        arrayList.addAll(list);
        return new C6740q2(arrayList);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6666Y1, java.util.AbstractList, java.util.List
    public final Object remove(int i8) {
        m11903a();
        Object remove = this.f27162n.remove(i8);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof C6680b2)) {
            return new String((byte[]) remove, AbstractC6732o2.f27140a);
        }
        C6680b2 c6680b2 = (C6680b2) remove;
        Charset charset = AbstractC6732o2.f27140a;
        if (c6680b2.mo11911h() == 0) {
            return "";
        }
        return new String(c6680b2.f26965n, 0, c6680b2.mo11911h(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i8, Object obj) {
        m11903a();
        Object obj2 = this.f27162n.set(i8, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof C6680b2)) {
            return new String((byte[]) obj2, AbstractC6732o2.f27140a);
        }
        C6680b2 c6680b2 = (C6680b2) obj2;
        Charset charset = AbstractC6732o2.f27140a;
        if (c6680b2.mo11911h() == 0) {
            return "";
        }
        return new String(c6680b2.f26965n, 0, c6680b2.mo11911h(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27162n.size();
    }

    public C6740q2(ArrayList arrayList) {
        super(true);
        this.f27162n = arrayList;
    }

    public C6740q2() {
        super(false);
        this.f27162n = Collections.EMPTY_LIST;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6666Y1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f27162n.size(), collection);
    }
}
