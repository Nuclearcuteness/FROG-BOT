package p278g1;

import java.util.UUID;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: g1.c */
/* loaded from: classes3.dex */
public final class C7376c extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: o */
    public static final C7376c f30248o = new C7376c(0, 0);

    /* renamed from: p */
    public static final C7376c f30249p = new C7376c(0, 1);

    /* renamed from: q */
    public static final C7376c f30250q = new C7376c(0, 2);

    /* renamed from: n */
    public final /* synthetic */ int f30251n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7376c(int i8, int i9) {
        super(i8);
        this.f30251n = i9;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f30251n) {
        }
        return UUID.randomUUID();
    }
}
