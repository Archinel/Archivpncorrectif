package hev.htproxy

/**
 * Wrapper JNI de hev-socks5-tunnel (libhev-socks5-tunnel.so compilée par le workflow).
 * Le nom de classe doit rester identique.
 *
 * IMPORTANT : les signatures ci-dessous doivent correspondre EXACTEMENT à celles
 * enregistrées côté C dans hev-jni.c (native_methods[]), sinon RegisterNatives
 * echoue silencieusement et tout appel ulterieur a une methode mal enregistree
 * provoque un abort() du runtime ART (SIGABRT) - c'etait la cause du crash natif.
 * Reel signatures C : TProxyStartService "(Ljava/lang/String;I)Z" (booleen, pas void),
 * TProxyStopService "()Z" (booleen, pas void), TProxyIsRunning "()Z" (absente avant).
 */
object TProxyService {
    init { System.loadLibrary("hev-socks5-tunnel") }
    @JvmStatic external fun TProxyStartService(configPath: String, fd: Int): Boolean
    @JvmStatic external fun TProxyStopService(): Boolean
    @JvmStatic external fun TProxyIsRunning(): Boolean
    @JvmStatic external fun TProxyGetStats(): LongArray?
}
