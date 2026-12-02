package p094K7;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.LogRecord;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p266e7.AbstractC7049p;

/* renamed from: K7.d */
/* loaded from: classes.dex */
public final class C2729d extends Handler {

    /* renamed from: a */
    public static final C2729d f9713a = new C2729d();

    @Override // java.util.logging.Handler
    public final void publish(LogRecord logRecord) {
        int min;
        AbstractC5444k.m9028h(logRecord, "record");
        CopyOnWriteArraySet copyOnWriteArraySet = AbstractC2728c.f9711a;
        String loggerName = logRecord.getLoggerName();
        AbstractC5444k.m9027g(loggerName, "record.loggerName");
        int m9679r = AbstractC5852a.m9679r(logRecord);
        String message = logRecord.getMessage();
        AbstractC5444k.m9027g(message, "record.message");
        Throwable thrown = logRecord.getThrown();
        String str = (String) AbstractC2728c.f9712b.get(loggerName);
        if (str == null) {
            str = AbstractC7049p.m12332D1(23, loggerName);
        }
        if (Log.isLoggable(str, m9679r)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i8 = 0;
            while (i8 < length) {
                int m12351Z0 = AbstractC7049p.m12351Z0(message, '\n', i8, 4);
                if (m12351Z0 == -1) {
                    m12351Z0 = length;
                }
                while (true) {
                    min = Math.min(m12351Z0, i8 + 4000);
                    String substring = message.substring(i8, min);
                    AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(m9679r, str, substring);
                    if (min >= m12351Z0) {
                        break;
                    } else {
                        i8 = min;
                    }
                }
                i8 = min + 1;
            }
        }
    }

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }
}
