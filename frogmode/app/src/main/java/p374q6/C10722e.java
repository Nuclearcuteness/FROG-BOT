package p374q6;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.BufferedWriter;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p356o6.C10353b;
import p356o6.C10354c;
import p356o6.InterfaceC10355d;
import p356o6.InterfaceC10356e;
import p356o6.InterfaceC10357f;
import p356o6.InterfaceC10358g;

/* renamed from: q6.e */
/* loaded from: classes3.dex */
public final class C10722e implements InterfaceC10356e, InterfaceC10358g {

    /* renamed from: a */
    public final boolean f45655a = true;

    /* renamed from: b */
    public final JsonWriter f45656b;

    /* renamed from: c */
    public final HashMap f45657c;

    /* renamed from: d */
    public final HashMap f45658d;

    /* renamed from: e */
    public final C10718a f45659e;

    /* renamed from: f */
    public final boolean f45660f;

    public C10722e(BufferedWriter bufferedWriter, HashMap hashMap, HashMap hashMap2, C10718a c10718a, boolean z8) {
        this.f45656b = new JsonWriter(bufferedWriter);
        this.f45657c = hashMap;
        this.f45658d = hashMap2;
        this.f45659e = c10718a;
        this.f45660f = z8;
    }

    @Override // p356o6.InterfaceC10356e
    /* renamed from: a */
    public final InterfaceC10356e mo16582a(C10354c c10354c, long j8) {
        String str = c10354c.f44211a;
        m17198g();
        JsonWriter jsonWriter = this.f45656b;
        jsonWriter.name(str);
        m17198g();
        jsonWriter.value(j8);
        return this;
    }

    @Override // p356o6.InterfaceC10358g
    /* renamed from: b */
    public final InterfaceC10358g mo16584b(String str) {
        m17198g();
        this.f45656b.value(str);
        return this;
    }

    @Override // p356o6.InterfaceC10358g
    /* renamed from: c */
    public final InterfaceC10358g mo16585c(boolean z8) {
        m17198g();
        this.f45656b.value(z8);
        return this;
    }

    @Override // p356o6.InterfaceC10356e
    /* renamed from: d */
    public final InterfaceC10356e mo16583d(C10354c c10354c, Object obj) {
        m17197f(obj, c10354c.f44211a);
        return this;
    }

    /* renamed from: e */
    public final C10722e m17196e(Object obj) {
        int i8 = 0;
        JsonWriter jsonWriter = this.f45656b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m17196e(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m17197f(entry.getValue(), (String) key);
                    } catch (ClassCastException e3) {
                        throw new C10353b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e3);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            InterfaceC10355d interfaceC10355d = (InterfaceC10355d) this.f45657c.get(obj.getClass());
            if (interfaceC10355d != null) {
                jsonWriter.beginObject();
                interfaceC10355d.mo16580a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            InterfaceC10357f interfaceC10357f = (InterfaceC10357f) this.f45658d.get(obj.getClass());
            if (interfaceC10357f != null) {
                interfaceC10357f.mo16580a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                jsonWriter.beginObject();
                this.f45659e.mo16580a(obj, this);
                throw null;
            }
            String name = ((Enum) obj).name();
            m17198g();
            jsonWriter.value(name);
            return this;
        }
        if (obj instanceof byte[]) {
            m17198g();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i8 < length) {
                jsonWriter.value(r8[i8]);
                i8++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i8 < length2) {
                long j8 = jArr[i8];
                m17198g();
                jsonWriter.value(j8);
                i8++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i8 < length3) {
                jsonWriter.value(dArr[i8]);
                i8++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i8 < length4) {
                jsonWriter.value(zArr[i8]);
                i8++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i8 < length5) {
                m17196e(numberArr[i8]);
                i8++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i8 < length6) {
                m17196e(objArr[i8]);
                i8++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    /* renamed from: f */
    public final C10722e m17197f(Object obj, String str) {
        boolean z8 = this.f45660f;
        JsonWriter jsonWriter = this.f45656b;
        if (z8) {
            if (obj == null) {
                return this;
            }
            m17198g();
            jsonWriter.name(str);
            m17196e(obj);
            return this;
        }
        m17198g();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        m17196e(obj);
        return this;
    }

    /* renamed from: g */
    public final void m17198g() {
        if (!this.f45655a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
