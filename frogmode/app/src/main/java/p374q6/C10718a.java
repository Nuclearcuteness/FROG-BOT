package p374q6;

import java.util.Map;
import p356o6.C10353b;
import p356o6.InterfaceC10355d;
import p356o6.InterfaceC10356e;
import p382r6.C10802e;

/* renamed from: q6.a */
/* loaded from: classes3.dex */
public final /* synthetic */ class C10718a implements InterfaceC10355d {

    /* renamed from: a */
    public final /* synthetic */ int f45644a;

    @Override // p356o6.InterfaceC10352a
    /* renamed from: a */
    public final void mo16580a(Object obj, Object obj2) {
        switch (this.f45644a) {
            case 0:
                throw new C10353b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                InterfaceC10356e interfaceC10356e = (InterfaceC10356e) obj2;
                interfaceC10356e.mo16583d(C10802e.f45979g, entry.getKey());
                interfaceC10356e.mo16583d(C10802e.f45980h, entry.getValue());
                return;
            default:
                throw new C10353b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
