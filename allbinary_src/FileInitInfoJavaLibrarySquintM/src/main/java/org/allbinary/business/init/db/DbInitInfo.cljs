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
;; package org.allbinary.business.init.db

(ns DbInitInfo (:require-macros [JR]))

(JR/register 'DbInitInfo 'DbConnectionInfo '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :directory nil)
  (JR/fdefault this :httpData nil)
  (JR/fdefault this :GET_URL nil)
  (JR/fdefault this :PACKAGE nil)
  (JR/fdefault this :initFileName nil)
  (JR/fdefault this :hasRead false)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :directory (JR/scall 'Directory :jm_getInstance_0))
    (JR/fset this :httpData (JR/scall 'HttpData :jm_getInstance_0))
    (JR/fset this :GET_URL "getUrl")
    (JR/fset this :PACKAGE (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :DBINITPATH))
    (JR/fset this :hasRead false)
  this)

    
(defn jinit_2 [this p_initFileName p_read]
  (let [ l_initFileName (volatile! p_initFileName) l_read (volatile! p_read)]
        (DbConnectionInfo/jinit_0 this) (jinitfields this)
        (JR/fset this :initFileName @l_initFileName)
        (if @l_read
            (do
            (JR/invoke this :jm_updateIfNeeded_0))
            (do
            (JR/invoke this :jm_setHasRead_1 true))))
  this)

(defn jnew_2 [p_initFileName p_read ]
  (let [o (JR/alloc 'DbInitInfo)] (jinit_2 o p_initFileName p_read) o))

    
(defn jm_getUrl_0 [this]
  (let [ l_url (volatile! nil)]
        (vreset! l_url (JR/invoke-super 'DbConnectionInfo this :jm_getUrl_0))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADER))
            (do
            (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s (JR/fget (JR/fget this :httpData) :URL_LABEL)) (JR/s @l_url)) this (JR/fget this :GET_URL))))
        @l_url))

    
(defn jm_write_0 [this]
  (let [ l_PATH (volatile! nil) l_FILEABPATH (volatile! nil) l_newFile (volatile! nil) l_dataOutputStream (volatile! nil) l_cryptedJdbcDriver (volatile! nil) l_cryptedName (volatile! nil) l_cryptedUserName (volatile! nil) l_cryptedPassword (volatile! nil) l_cryptedSchema (volatile! nil) l_cryptedServer (volatile! nil) l_cryptedPort (volatile! nil) l_e (volatile! nil)]
        (vreset! l_PATH (AbPath/jnew_2 (str (JR/s (JR/scall 'URLGLOBALS :jm_getWebappPath_0)) (JR/s (JR/fget this :PACKAGE))) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (JR/invoke (JR/fget this :directory) :jm_create_1 @l_PATH)
        (vreset! l_FILEABPATH (AbPath/jnew_2 (str (JR/s (JR/scall 'URLGLOBALS :jm_getWebappPath_0)) (JR/s (JR/fget this :PACKAGE))) (JR/fget this :initFileName)))
        (try (do
            (vreset! l_newFile (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 @l_FILEABPATH))
            (JR/invoke @l_newFile :jm_createNewFile_0)
            (vreset! l_dataOutputStream (JR/invoke (JR/scall 'DataOutputStreamFactory :jm_getInstance_0) :jm_getInstanceForAbFile_1 @l_newFile))
            (try (do
                (vreset! l_cryptedJdbcDriver (JR/invoke (JR/invoke (WeakCrypt/jnew_1 1) :jm_encrypt_1 (JR/invoke this :jm_getJdbcDriver_0)) :jm_getBytes_0))
                (vreset! l_cryptedName (JR/invoke (JR/invoke (WeakCrypt/jnew_1 2) :jm_encrypt_1 (JR/invoke this :jm_getName_0)) :jm_getBytes_0))
                (vreset! l_cryptedUserName (JR/invoke (JR/invoke (WeakCrypt/jnew_1 3) :jm_encrypt_1 (JR/invoke this :jm_getUserName_0)) :jm_getBytes_0))
                (vreset! l_cryptedPassword (JR/invoke (JR/invoke (WeakCrypt/jnew_1 4) :jm_encrypt_1 (JR/invoke this :jm_getPassword_0)) :jm_getBytes_0))
                (vreset! l_cryptedSchema (JR/invoke (JR/invoke (WeakCrypt/jnew_1 5) :jm_encrypt_1 (JR/invoke this :jm_getSchema_0)) :jm_getBytes_0))
                (vreset! l_cryptedServer (JR/invoke (JR/invoke (WeakCrypt/jnew_1 6) :jm_encrypt_1 (JR/invoke this :jm_getServer_0)) :jm_getBytes_0))
                (vreset! l_cryptedPort (JR/invoke (JR/invoke (WeakCrypt/jnew_1 7) :jm_encrypt_1 (JR/invoke this :jm_getPort_0)) :jm_getBytes_0))
                (JR/invoke @l_dataOutputStream :jm_writeUTF_1 (JR/scall 'DatabaseEncoder :jm_encode_1 @l_cryptedJdbcDriver))
                (JR/invoke @l_dataOutputStream :jm_writeUTF_1 (JR/scall 'DatabaseEncoder :jm_encode_1 @l_cryptedName))
                (JR/invoke @l_dataOutputStream :jm_writeUTF_1 (JR/scall 'DatabaseEncoder :jm_encode_1 @l_cryptedUserName))
                (JR/invoke @l_dataOutputStream :jm_writeUTF_1 (JR/scall 'DatabaseEncoder :jm_encode_1 @l_cryptedPassword))
                (JR/invoke @l_dataOutputStream :jm_writeUTF_1 (JR/scall 'DatabaseEncoder :jm_encode_1 @l_cryptedSchema))
                (JR/invoke @l_dataOutputStream :jm_writeUTF_1 (JR/scall 'DatabaseEncoder :jm_encode_1 @l_cryptedServer))
                (JR/invoke @l_dataOutputStream :jm_writeUTF_1 (JR/scall 'DatabaseEncoder :jm_encode_1 @l_cryptedPort))
                (JR/fset this :hasRead false))
                (finally
                (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_dataOutputStream))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                (do
                (JR/scall 'PreLogUtil :jm_putOE_4 (str (JR/s "Failed Write: ") (JR/s (JR/to-string-of @l_FILEABPATH))) this "write" @l_e)))) :else (throw jt)))))))

    
(defn jm_load_0 [this]
  (let [ l_FILEABPATH (volatile! nil) l_file (volatile! nil) l_iFile (volatile! nil) l_iData (volatile! nil) l_decryptedJdbcDriver (volatile! nil) l_decryptedName (volatile! nil) l_decryptedUserName (volatile! nil) l_decryptedPassword (volatile! nil) l_decryptedSchema (volatile! nil) l_decryptedServer (volatile! nil) l_decryptedPort (volatile! nil) l_stringUtil (volatile! nil) l_e (volatile! nil)]
        (vreset! l_FILEABPATH (AbPath/jnew_2 (str (JR/s (JR/scall 'URLGLOBALS :jm_getWebappPath_0)) (JR/s (JR/fget this :PACKAGE))) (JR/fget this :initFileName)))
        (try (do
            (vreset! l_file (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 @l_FILEABPATH))
            (if (JR/invoke @l_file :jm_isFile_0)
                (do
                (vreset! l_iFile (JR/scall 'AbFileInputStream :jm_createFromAbFile_1 @l_file))
                (vreset! l_iData (AbDataInputStream/jnew_1 @l_iFile))
                (try (do
                    (vreset! l_decryptedJdbcDriver (JR/new-string (JR/scall 'DatabaseEncoder :jm_decode_1 (JR/invoke @l_iData :jm_readUTF_0))))
                    (vreset! l_decryptedName (JR/new-string (JR/scall 'DatabaseEncoder :jm_decode_1 (JR/invoke @l_iData :jm_readUTF_0))))
                    (vreset! l_decryptedUserName (JR/new-string (JR/scall 'DatabaseEncoder :jm_decode_1 (JR/invoke @l_iData :jm_readUTF_0))))
                    (vreset! l_decryptedPassword (JR/new-string (JR/scall 'DatabaseEncoder :jm_decode_1 (JR/invoke @l_iData :jm_readUTF_0))))
                    (vreset! l_decryptedSchema (JR/new-string (JR/scall 'DatabaseEncoder :jm_decode_1 (JR/invoke @l_iData :jm_readUTF_0))))
                    (vreset! l_decryptedServer (JR/new-string (JR/scall 'DatabaseEncoder :jm_decode_1 (JR/invoke @l_iData :jm_readUTF_0))))
                    (vreset! l_decryptedPort (JR/new-string (JR/scall 'DatabaseEncoder :jm_decode_1 (JR/invoke @l_iData :jm_readUTF_0))))
                    (JR/invoke this :jm_setJdbcDriver_1 (JR/invoke (WeakCrypt/jnew_1 1) :jm_decrypt_1 @l_decryptedJdbcDriver))
                    (JR/invoke this :jm_setName_1 (JR/invoke (WeakCrypt/jnew_1 2) :jm_decrypt_1 @l_decryptedName))
                    (JR/invoke this :jm_setUserName_1 (JR/invoke (WeakCrypt/jnew_1 3) :jm_decrypt_1 @l_decryptedUserName))
                    (JR/invoke this :jm_setPassword_1 (JR/invoke (WeakCrypt/jnew_1 4) :jm_decrypt_1 @l_decryptedPassword))
                    (JR/invoke this :jm_setSchema_1 (JR/invoke (WeakCrypt/jnew_1 5) :jm_decrypt_1 @l_decryptedSchema))
                    (JR/invoke this :jm_setServer_1 (JR/invoke (WeakCrypt/jnew_1 6) :jm_decrypt_1 @l_decryptedServer))
                    (JR/invoke this :jm_setPort_1 (JR/invoke (WeakCrypt/jnew_1 7) :jm_decrypt_1 @l_decryptedPort))
                    (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0)))
                    (finally
                    (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_iData))))
                (do
                (JR/fset this :hasRead false)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADER))
                    (do
                    (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "Not a File - Failed Loading: ") (JR/s (JR/to-string-of @l_FILEABPATH))) this (JR/fget (JR/fget this :commonStrings) :LOAD)))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                (do
                (JR/scall 'PreLogUtil :jm_putOE_4 (str (JR/s "Failed Loading: ") (JR/s (JR/to-string-of @l_FILEABPATH))) this (JR/fget (JR/fget this :commonStrings) :LOAD) @l_e)))) :else (throw jt)))))))

    
(defn jm_setHasRead_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :hasRead @l_value)))
(JR/signature 'DbInitInfo :jm_setHasRead_1 "Z" 'jm_setHasRead_1)

    
(defn jm_updateIfNeeded_0 [this]
  (let [ l_e (volatile! nil)]
        (try (do
            (if (not (JR/fget this :hasRead))
                (do
                (JR/fset this :hasRead true)
                (JR/invoke this :jm_load_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                (do
                (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "updateIfNeeded" @l_e)))) :else (throw jt)))))))

    
(defn jm_getName_0 [this]
  (let []
        (JR/invoke this :jm_updateIfNeeded_0)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADER))
            (do
            (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "Name: ") (JR/s (JR/invoke-super 'DbConnectionInfo this :jm_getName_0))) this "getName")))
        (JR/invoke-super 'DbConnectionInfo this :jm_getName_0)))

    
(defn jm_getUserName_0 [this]
  (let []
        (JR/invoke this :jm_updateIfNeeded_0)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADER))
            (do
            (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "Name: ") (JR/s (JR/invoke-super 'DbConnectionInfo this :jm_getUserName_0))) this "getUserName")))
        (JR/invoke-super 'DbConnectionInfo this :jm_getUserName_0)))

    
(defn jm_getPassword_0 [this]
  (let []
        (JR/invoke this :jm_updateIfNeeded_0)
        (JR/invoke-super 'DbConnectionInfo this :jm_getPassword_0)))

    
(defn jm_getSchema_0 [this]
  (let []
        (JR/invoke this :jm_updateIfNeeded_0)
        (JR/invoke-super 'DbConnectionInfo this :jm_getSchema_0)))

    
(defn jm_getServer_0 [this]
  (let []
        (JR/invoke this :jm_updateIfNeeded_0)
        (JR/invoke-super 'DbConnectionInfo this :jm_getServer_0)))

    
(defn jm_getPort_0 [this]
  (let []
        (JR/invoke this :jm_updateIfNeeded_0)
        (JR/invoke-super 'DbConnectionInfo this :jm_getPort_0)))



