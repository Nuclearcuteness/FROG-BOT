package p092K5;

import android.text.TextUtils;
import android.util.Log;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p083J5.C1930b;
import p126O5.C3474a;
import p188W.AbstractC5147m;

/* renamed from: K5.a */
/* loaded from: classes3.dex */
public abstract class AbstractC2713a {

    /* renamed from: a */
    public static final C1930b f9697a = new C1930b("MetadataUtils", null);

    /* renamed from: b */
    public static final String[] f9698b;

    /* renamed from: c */
    public static final String f9699c;

    static {
        String[] strArr = {"Z", "+hh", "+hhmm", "+hh:mm"};
        f9698b = strArr;
        f9699c = "yyyyMMdd'T'HHmmss".concat(String.valueOf(strArr[0]));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fa  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Calendar m4911a(String str) {
        String substring;
        String substring2;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        C1930b c1930b = f9697a;
        if (isEmpty) {
            c1930b.m3977b("Input string is empty or null", new Object[0]);
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            c1930b.m3977b("Input string is empty or null", new Object[0]);
        } else {
            try {
                substring = str.substring(0, 8);
            } catch (IndexOutOfBoundsException e3) {
                Log.e(c1930b.f6967a, c1930b.m3979d("Error extracting the date", new Object[0]), e3);
            }
            if (!TextUtils.isEmpty(substring)) {
                c1930b.m3977b("Invalid date format", new Object[0]);
                return null;
            }
            try {
                if (TextUtils.isEmpty(str)) {
                    c1930b.m3977b("string is empty or null", new Object[0]);
                } else {
                    int indexOf = str.indexOf(84);
                    int i8 = indexOf + 1;
                    if (indexOf == 8) {
                        try {
                            substring2 = str.substring(i8);
                            if (substring2.length() != 6) {
                                char charAt = substring2.charAt(6);
                                String[] strArr = f9698b;
                                if (charAt == '+' || charAt == '-') {
                                    int length = substring2.length();
                                    if (length == strArr[1].length() + 6 || length == strArr[2].length() + 6 || length == strArr[3].length() + 6) {
                                        substring2 = substring2.replaceAll("([\\+\\-]\\d\\d):(\\d\\d)", "$1$2");
                                    }
                                } else if (charAt == 'Z' && substring2.length() == strArr[0].length() + 6) {
                                    substring2 = String.valueOf(substring2.substring(0, substring2.length() - 1)).concat("+0000");
                                }
                            }
                        } catch (IndexOutOfBoundsException e8) {
                            Log.e(c1930b.f6967a, c1930b.m3979d("Error extracting the time substring: %s", new Object[0]), e8);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            substring = AbstractC5147m.m8428G(substring, "T", substring2);
                            str2 = substring2.length() == 6 ? "yyyyMMdd'T'HHmmss" : f9699c;
                        } else {
                            str2 = "yyyyMMdd";
                        }
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(new SimpleDateFormat(str2).parse(substring));
                        return calendar;
                    }
                    c1930b.m3977b("T delimeter is not found", new Object[0]);
                }
                calendar.setTime(new SimpleDateFormat(str2).parse(substring));
                return calendar;
            } catch (ParseException e9) {
                Log.e(c1930b.f6967a, c1930b.m3979d("Error parsing string", new Object[0]), e9);
                return null;
            }
            substring2 = null;
            if (TextUtils.isEmpty(substring2)) {
            }
            Calendar calendar2 = Calendar.getInstance();
        }
        substring = null;
        if (!TextUtils.isEmpty(substring)) {
        }
    }

    /* renamed from: b */
    public static JSONArray m4912b(ArrayList arrayList) {
        arrayList.getClass();
        JSONArray jSONArray = new JSONArray();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C3474a c3474a = (C3474a) obj;
            c3474a.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", c3474a.f12586n.toString());
                jSONObject.put("width", c3474a.f12587o);
                jSONObject.put("height", c3474a.f12588p);
            } catch (JSONException unused) {
            }
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    /* renamed from: c */
    public static void m4913c(ArrayList arrayList, JSONArray jSONArray) {
        try {
            arrayList.clear();
            for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                try {
                    arrayList.add(new C3474a(jSONArray.getJSONObject(i8)));
                } catch (IllegalArgumentException unused) {
                }
            }
        } catch (JSONException unused2) {
        }
    }
}
