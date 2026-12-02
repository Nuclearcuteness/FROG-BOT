package p166T3;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p129P.AbstractC3488b;
import p195W6.AbstractC5444k;
import p304j$.util.Objects;
import p349o.AbstractC10303E;

/* renamed from: T3.i */
/* loaded from: classes.dex */
public final class C4508i {

    /* renamed from: b */
    public static final C4508i f17452b;

    /* renamed from: a */
    public final HashMap f17453a;

    static {
        C4508i c4508i = new C4508i(new LinkedHashMap());
        AbstractC3488b.m6395f0(c4508i);
        f17452b = c4508i;
    }

    public C4508i(C4508i c4508i) {
        AbstractC5444k.m9028h(c4508i, "other");
        this.f17453a = new HashMap(c4508i.f17453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a A[Catch: ClassNotFoundException -> 0x0065, IOException -> 0x0067, TRY_LEAVE, TryCatch #6 {IOException -> 0x0067, ClassNotFoundException -> 0x0065, blocks: (B:10:0x0017, B:12:0x002e, B:15:0x0035, B:17:0x003a, B:25:0x005a, B:33:0x0061, B:34:0x0064, B:35:0x0069, B:46:0x009c, B:56:0x00c2, B:57:0x00c5), top: B:9:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069 A[Catch: ClassNotFoundException -> 0x0065, IOException -> 0x0067, TRY_LEAVE, TryCatch #6 {IOException -> 0x0067, ClassNotFoundException -> 0x0065, blocks: (B:10:0x0017, B:12:0x002e, B:15:0x0035, B:17:0x003a, B:25:0x005a, B:33:0x0061, B:34:0x0064, B:35:0x0069, B:46:0x009c, B:56:0x00c2, B:57:0x00c5), top: B:9:0x0017 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C4508i m7559a(byte[] bArr) {
        String str;
        String str2;
        ByteArrayInputStream byteArrayInputStream;
        byte[] bArr2;
        byte b8;
        int i8;
        boolean z8;
        AbstractC5444k.m9028h(bArr, "bytes");
        if (bArr.length > 10240) {
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        }
        if (bArr.length == 0) {
            return f17452b;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            bArr2 = new byte[2];
            byteArrayInputStream.read(bArr2);
            b8 = (byte) (-21267);
            i8 = 0;
        } catch (IOException e3) {
            str2 = AbstractC4509j.f17454a;
            C4521v.m7575e().m7580d(str2, "Error in Data#fromByteArray: ", e3);
        } catch (ClassNotFoundException e8) {
            str = AbstractC4509j.f17454a;
            C4521v.m7575e().m7580d(str, "Error in Data#fromByteArray: ", e8);
        }
        if (bArr2[0] == ((byte) 16777132)) {
            z8 = true;
            if (bArr2[1] == b8) {
                byteArrayInputStream.reset();
                if (z8) {
                    DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                    try {
                        short readShort = dataInputStream.readShort();
                        if (readShort != -21521) {
                            throw new IllegalStateException(AbstractC10303E.m16467u(readShort, "Magic number doesn't match: ").toString());
                        }
                        short readShort2 = dataInputStream.readShort();
                        if (readShort2 != 1) {
                            throw new IllegalStateException(AbstractC10303E.m16467u(readShort2, "Unsupported version number: ").toString());
                        }
                        int readInt = dataInputStream.readInt();
                        while (i8 < readInt) {
                            Serializable m6362C = AbstractC3488b.m6362C(dataInputStream.readByte(), dataInputStream);
                            String readUTF = dataInputStream.readUTF();
                            AbstractC5444k.m9027g(readUTF, "key");
                            linkedHashMap.put(readUTF, m6362C);
                            i8++;
                        }
                        dataInputStream.close();
                    } finally {
                    }
                } else {
                    ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        int readInt2 = objectInputStream.readInt();
                        while (i8 < readInt2) {
                            String readUTF2 = objectInputStream.readUTF();
                            AbstractC5444k.m9027g(readUTF2, "readUTF()");
                            linkedHashMap.put(readUTF2, objectInputStream.readObject());
                            i8++;
                        }
                        objectInputStream.close();
                    } finally {
                    }
                }
                return new C4508i(linkedHashMap);
            }
        }
        z8 = false;
        byteArrayInputStream.reset();
        if (z8) {
        }
        return new C4508i(linkedHashMap);
    }

    /* renamed from: b */
    public final int m7560b(int i8, String str) {
        Object valueOf = Integer.valueOf(i8);
        Object obj = this.f17453a.get(str);
        if (obj instanceof Integer) {
            valueOf = obj;
        }
        return ((Number) valueOf).intValue();
    }

    /* renamed from: c */
    public final String m7561c(String str) {
        Object obj = this.f17453a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* renamed from: d */
    public final boolean m7562d(String str) {
        Object obj = this.f17453a.get(str);
        return obj != null && String.class.isAssignableFrom(obj.getClass());
    }

    public final boolean equals(Object obj) {
        boolean z8;
        if (this != obj) {
            if (obj != null && C4508i.class.equals(obj.getClass())) {
                HashMap hashMap = this.f17453a;
                Set<String> keySet = hashMap.keySet();
                HashMap hashMap2 = ((C4508i) obj).f17453a;
                if (AbstractC5444k.m9023c(keySet, hashMap2.keySet())) {
                    for (String str : keySet) {
                        Object obj2 = hashMap.get(str);
                        Object obj3 = hashMap2.get(str);
                        if (obj2 == null || obj3 == null) {
                            z8 = obj2 == obj3;
                        } else {
                            if (obj2 instanceof Object[]) {
                                Object[] objArr = (Object[]) obj2;
                                if (obj3 instanceof Object[]) {
                                    z8 = AbstractC1145n.m2263W(objArr, (Object[]) obj3);
                                }
                            }
                            z8 = obj2.equals(obj3);
                        }
                        if (!z8) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i8 = 0;
        for (Map.Entry entry : this.f17453a.entrySet()) {
            Object value = entry.getValue();
            i8 += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value) : entry.hashCode();
        }
        return i8 * 31;
    }

    public final String toString() {
        String str = "Data {" + AbstractC1147p.m2306R0(this.f17453a.entrySet(), null, null, null, 0, null, C4507h.f17451n, 31) + "}";
        AbstractC5444k.m9027g(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }

    public C4508i(LinkedHashMap linkedHashMap) {
        AbstractC5444k.m9028h(linkedHashMap, "values");
        this.f17453a = new HashMap(linkedHashMap);
    }
}
