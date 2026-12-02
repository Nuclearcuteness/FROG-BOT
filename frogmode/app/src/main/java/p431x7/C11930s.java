package p431x7;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import p204X6.InterfaceC5668a;
import p423w7.C11862s;

/* renamed from: x7.s */
/* loaded from: classes3.dex */
public final class C11930s implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public final C11862s f50392m;

    /* renamed from: n */
    public final C11905E f50393n;

    /* renamed from: o */
    public final KSerializer f50394o;

    /* renamed from: p */
    public boolean f50395p = true;

    /* renamed from: q */
    public boolean f50396q;

    public C11930s(C11862s c11862s, C11905E c11905e, KSerializer kSerializer) {
        this.f50392m = c11862s;
        this.f50393n = c11905e;
        this.f50394o = kSerializer;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f50396q) {
            return false;
        }
        C11905E c11905e = this.f50393n;
        if (c11905e.m19112x() != 9) {
            if (c11905e.m19112x() != 10 || this.f50396q) {
                return true;
            }
            c11905e.m19110s((byte) 9, true);
            throw null;
        }
        this.f50396q = true;
        c11905e.m19101g((byte) 9);
        if (c11905e.m19112x() == 10) {
            return false;
        }
        if (c11905e.m19112x() != 8) {
            c11905e.m19108p();
            return false;
        }
        AbstractC11912a.m19094r(c11905e, "There is a start of the new array after the one parsed to sequence. ARRAY_WRAPPED mode doesn't merge consecutive arrays.\nIf you need to parse a stream of arrays, please use WHITESPACE_SEPARATED mode instead.", 0, null, 6);
        throw null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        boolean z8 = this.f50395p;
        C11905E c11905e = this.f50393n;
        if (z8) {
            this.f50395p = false;
        } else {
            c11905e.mo19085h(',');
        }
        EnumC11911K enumC11911K = EnumC11911K.f50347o;
        KSerializer kSerializer = this.f50394o;
        return new C11906F(this.f50392m, enumC11911K, c11905e, kSerializer.getDescriptor(), null).mo15791g(kSerializer);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
