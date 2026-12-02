package p050F6;

import java.util.AbstractList;
import java.util.List;
import p204X6.InterfaceC5670c;

/* renamed from: F6.i */
/* loaded from: classes.dex */
public abstract class AbstractC1140i extends AbstractList implements List, InterfaceC5670c {
    /* renamed from: a */
    public abstract int mo2246a();

    /* renamed from: h */
    public abstract Object mo2247h(int i8);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i8) {
        return mo2247h(i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo2246a();
    }
}
