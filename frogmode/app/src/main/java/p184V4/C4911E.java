package p184V4;

import java.util.List;
import p186V6.InterfaceC5040a;

/* renamed from: V4.E */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4911E implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f19677m;

    /* renamed from: n */
    public final /* synthetic */ List f19678n;

    public /* synthetic */ C4911E(int i8, List list) {
        this.f19677m = i8;
        this.f19678n = list;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f19677m) {
            case 2:
                int size = this.f19678n.size();
                if (size < 1) {
                    size = 1;
                }
                break;
        }
        return Integer.valueOf(this.f19678n.size());
    }
}
