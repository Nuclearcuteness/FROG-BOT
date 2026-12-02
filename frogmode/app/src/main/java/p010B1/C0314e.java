package p010B1;

import androidx.datastore.preferences.protobuf.AbstractC6103A;
import androidx.datastore.preferences.protobuf.AbstractC6130b;
import androidx.datastore.preferences.protobuf.AbstractC6170v;
import androidx.datastore.preferences.protobuf.AbstractC6174x;
import androidx.datastore.preferences.protobuf.C6126Y;
import androidx.datastore.preferences.protobuf.C6127Z;
import androidx.datastore.preferences.protobuf.C6140g;
import androidx.datastore.preferences.protobuf.C6172w;
import androidx.datastore.preferences.protobuf.InterfaceC6107E;
import androidx.datastore.preferences.protobuf.InterfaceC6123V;
import androidx.datastore.preferences.protobuf.InterfaceC6124W;
import androidx.datastore.preferences.protobuf.InterfaceC6177z;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p008B.AbstractC0203L;
import p407v.AbstractC11375i;

/* renamed from: B1.e */
/* loaded from: classes.dex */
public final class C0314e extends AbstractC6174x {
    private static final C0314e DEFAULT_INSTANCE;
    private static volatile InterfaceC6123V PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private InterfaceC6177z strings_ = C6126Y.m10373j();

    static {
        C0314e c0314e = new C0314e();
        DEFAULT_INSTANCE = c0314e;
        AbstractC6174x.m10551j(C0314e.class, c0314e);
    }

    /* renamed from: m */
    public static void m782m(C0314e c0314e, Iterable iterable) {
        AbstractC6130b abstractC6130b = (AbstractC6130b) c0314e.strings_;
        if (!abstractC6130b.m10380b()) {
            C6126Y c6126y = (C6126Y) abstractC6130b;
            int size = c6126y.size();
            c0314e.strings_ = c6126y.m10375l(size == 0 ? 10 : size * 2);
        }
        List list = c0314e.strings_;
        Charset charset = AbstractC6103A.f24613a;
        iterable.getClass();
        if (iterable instanceof InterfaceC6107E) {
            List m10319i = ((InterfaceC6107E) iterable).m10319i();
            AbstractC0203L.m524y(list);
            list.size();
            Iterator it = m10319i.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof C6140g) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr = (byte[]) next;
                C6140g.m10424h(bArr, 0, bArr.length);
                throw null;
            }
            return;
        }
        if (iterable instanceof InterfaceC6124W) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size2 = list.size();
        for (Object obj : iterable) {
            if (obj == null) {
                String str = "Element at index " + (list.size() - size2) + " is null.";
                for (int size3 = list.size() - 1; size3 >= size2; size3--) {
                    list.remove(size3);
                }
                throw new NullPointerException(str);
            }
            list.add(obj);
        }
    }

    /* renamed from: n */
    public static C0314e m783n() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: p */
    public static C0313d m784p() {
        return (C0313d) ((AbstractC6170v) DEFAULT_INSTANCE.mo778c(5));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6174x
    /* renamed from: c */
    public final Object mo778c(int i8) {
        InterfaceC6123V interfaceC6123V;
        switch (AbstractC11375i.m18602c(i8)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C6127Z(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new C0314e();
            case 4:
                return new C0313d();
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC6123V interfaceC6123V2 = PARSER;
                if (interfaceC6123V2 != null) {
                    return interfaceC6123V2;
                }
                synchronized (C0314e.class) {
                    try {
                        interfaceC6123V = PARSER;
                        if (interfaceC6123V == null) {
                            interfaceC6123V = new C6172w();
                            PARSER = interfaceC6123V;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return interfaceC6123V;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* renamed from: o */
    public final InterfaceC6177z m785o() {
        return this.strings_;
    }
}
