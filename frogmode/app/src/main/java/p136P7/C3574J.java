package p136P7;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* renamed from: P7.J */
/* loaded from: classes.dex */
public final class C3574J extends C3584f {

    /* renamed from: m */
    public final Socket f12956m;

    public C3574J(Socket socket) {
        this.f12956m = socket;
    }

    @Override // p136P7.C3584f
    /* renamed from: k */
    public final void mo2004k() {
        Socket socket = this.f12956m;
        try {
            socket.close();
        } catch (AssertionError e3) {
            if (!AbstractC3580b.m6628f(e3)) {
                throw e3;
            }
            AbstractC3603y.f13024a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e3);
        } catch (Exception e8) {
            AbstractC3603y.f13024a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e8);
        }
    }

    /* renamed from: l */
    public final IOException m6607l(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
