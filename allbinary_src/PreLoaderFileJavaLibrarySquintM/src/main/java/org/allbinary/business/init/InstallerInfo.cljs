;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.business.init

(ns InstallerInfo (:require-macros [JR]))

(JR/register 'InstallerInfo nil '[])

(def jsv_CLASS_LOCK_OBJECT (atom nil))
(def jsv_instance (atom nil))
(def jsv_INITFILENAME (atom nil))
(def jsv_PACKAGE (atom nil))
(def jsv_userName (atom nil))
(def jsv_password (atom nil))
(def jsv_hasRead (atom false))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASS_LOCK_OBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASS_LOCK_OBJECT)
(defn jstatic_set_CLASS_LOCK_OBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASS_LOCK_OBJECT v))
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))
(defn jstatic_INITFILENAME [] (JR/ensure-init jclinit-state jclinit) @jsv_INITFILENAME)
(defn jstatic_set_INITFILENAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_INITFILENAME v))
(defn jstatic_PACKAGE [] (JR/ensure-init jclinit-state jclinit) @jsv_PACKAGE)
(defn jstatic_set_PACKAGE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PACKAGE v))
(defn jstatic_userName [] (JR/ensure-init jclinit-state jclinit) @jsv_userName)
(defn jstatic_set_userName [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_userName v))
(defn jstatic_password [] (JR/ensure-init jclinit-state jclinit) @jsv_password)
(defn jstatic_set_password [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_password v))
(defn jstatic_hasRead [] (JR/ensure-init jclinit-state jclinit) @jsv_hasRead)
(defn jstatic_set_hasRead [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_hasRead v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASS_LOCK_OBJECT (JR/jvm-new java.lang.Object))
    (reset! jsv_instance (InstallerInfo/jnew_0))
    (reset! jsv_INITFILENAME "installerdata.dat")
    (reset! jsv_PACKAGE (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :INIT_PATH))
    (reset! jsv_userName (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
    (reset! jsv_password (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
    (reset! jsv_hasRead false)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InstallerInfo)] (jinit_0 o) o))

    
(defn jm_write_0 [this]
  (let [ l_FILEABPATH (volatile! nil) l_newFile (volatile! nil) l_dataOutputStream (volatile! nil) l_cryptedUserName (volatile! nil) l_cryptedPassword (volatile! nil) l_e (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_FILEABPATH (AbPath/jnew_2 (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s (InstallerInfo/jstatic_PACKAGE))) (InstallerInfo/jstatic_INITFILENAME)))
            (try (do
                (vreset! l_newFile (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 @l_FILEABPATH))
                (JR/invoke @l_newFile :jm_createNewFile_0)
                (vreset! l_dataOutputStream (JR/invoke (JR/scall 'DataOutputStreamFactory :jm_getInstance_0) :jm_getInstanceForAbFile_1 @l_newFile))
                (vreset! l_cryptedUserName (JR/invoke (JR/invoke (WeakCrypt/jnew_1 1) :jm_encrypt_1 (JR/invoke this :jm_getUserName_0)) :jm_getBytes_0))
                (vreset! l_cryptedPassword (JR/invoke (JR/invoke (WeakCrypt/jnew_1 2) :jm_encrypt_1 (JR/invoke this :jm_getPassword_0)) :jm_getBytes_0))
                (JR/invoke @l_dataOutputStream :jm_writeUTF_1 (JR/scall 'DatabaseEncoder :jm_encode_1 @l_cryptedUserName))
                (JR/invoke @l_dataOutputStream :jm_writeUTF_1 (JR/scall 'DatabaseEncoder :jm_encode_1 @l_cryptedPassword))
                (InstallerInfo/jstatic_set_hasRead false))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Failed" this "write")))
                (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_read_0 [this]
  (let [ l_FILEABPATH (volatile! nil) l_file (volatile! nil) l_iFile (volatile! nil) l_iData (volatile! nil) l_decryptedUserName (volatile! nil) l_decryptedPassword (volatile! nil) l_e (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_FILEABPATH (AbPath/jnew_2 (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s (InstallerInfo/jstatic_PACKAGE))) (InstallerInfo/jstatic_INITFILENAME)))
            (try (do
                (vreset! l_file (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 @l_FILEABPATH))
                (if (JR/invoke @l_file :jm_isFile_0)
                    (do
                    (vreset! l_iFile (AbFileLocalInputStream/jnew_1 @l_file))
                    (vreset! l_iData (AbDataInputStream/jnew_1 @l_iFile))
                    (vreset! l_decryptedUserName (JR/new-string (JR/scall 'DatabaseEncoder :jm_decode_1 (JR/invoke @l_iData :jm_readUTF_0))))
                    (vreset! l_decryptedPassword (JR/new-string (JR/scall 'DatabaseEncoder :jm_decode_1 (JR/invoke @l_iData :jm_readUTF_0))))
                    (JR/invoke this :jm_setUserName_1 (JR/invoke (WeakCrypt/jnew_1 1) :jm_decrypt_1 @l_decryptedUserName))
                    (JR/invoke this :jm_setPassword_1 (JR/invoke (WeakCrypt/jnew_1 2) :jm_decrypt_1 @l_decryptedPassword)))
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADER))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Not a File - Failed Loading: ") (JR/s (JR/to-string-of @l_FILEABPATH))) this "read"))))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Failed" this "read")))) :else (throw jt))))))))

    
(defn jm_setHasRead_1 [p_value]
  (let [this nil l_value p_value]
        (JR/locking (InstallerInfo/jstatic_CLASS_LOCK_OBJECT)
            (InstallerInfo/jstatic_set_hasRead l_value))))

    
(defn jm_setUserName_1 [this p_userName]
  (let [ l_userName p_userName]
        (InstallerInfo/jstatic_set_userName l_userName)))
(JR/signature 'InstallerInfo :jm_setUserName_1 "Ljava/lang/String;" 'jm_setUserName_1)

    
(defn jm_setPassword_1 [this p_password]
  (let [ l_password p_password]
        (InstallerInfo/jstatic_set_password l_password)))
(JR/signature 'InstallerInfo :jm_setPassword_1 "Ljava/lang/String;" 'jm_setPassword_1)

    
(defn jm_updateIfNeeded_0 [this]
  (let []
        (JR/locking (JR/fget this :lockObject)
            (if (not (InstallerInfo/jstatic_hasRead))
                (do
                (InstallerInfo/jstatic_set_hasRead true)
                (InstallerInfo/jm_read_0 this)
                (if (or (nil? (InstallerInfo/jstatic_userName)) (nil? (InstallerInfo/jstatic_password)))
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADER))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Failed" this "updateIfNeeded"))))))))))

    
(defn jm_getUserName_0 [this]
  (let []
        (InstallerInfo/jm_updateIfNeeded_0 this)
        (InstallerInfo/jstatic_userName)))

    
(defn jm_getPassword_0 [this]
  (let []
        (InstallerInfo/jm_updateIfNeeded_0 this)
        (InstallerInfo/jstatic_password)))

    
(defn jm_isValid_2 [this p_userName p_password]
  (let [ l_userName p_userName l_password p_password](JR/method
        (InstallerInfo/jm_updateIfNeeded_0 this)
        (if (and (and (and (some? (InstallerInfo/jstatic_userName)) (== (JR/invoke (InstallerInfo/jstatic_userName) :jm_compareTo_1 l_userName) 0)) (some? (InstallerInfo/jstatic_password))) (== (JR/invoke (InstallerInfo/jstatic_password) :jm_compareTo_1 l_password) 0))
            (do
            (JR/jreturn true)))
        false)))
(JR/signature 'InstallerInfo :jm_isValid_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_isValid_2)



