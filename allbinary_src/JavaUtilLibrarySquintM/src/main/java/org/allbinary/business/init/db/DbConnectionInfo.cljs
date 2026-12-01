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

(ns DbConnectionInfo (:require-macros [JR]))

(JR/register 'DbConnectionInfo nil '[DatabaseConnectionInfoInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :jdbcDriver nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :userName nil)
  (JR/fdefault this :password nil)
  (JR/fdefault this :schema nil)
  (JR/fdefault this :server nil)
  (JR/fdefault this :port nil)
  (JR/fdefault this :url nil)
  (JR/fdefault this :host nil)
  (JR/fdefault this :SCHEMA_SEP nil)
  (JR/fdefault this :USER_NAME_KEY nil)
  (JR/fdefault this :PASSWORD_KEY nil)
    (JR/fset this :SCHEMA_SEP "://")
    (JR/fset this :USER_NAME_KEY "?user=")
    (JR/fset this :PASSWORD_KEY "&password=")
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'DbConnectionInfo)] (jinit_0 o) o))

    
(defn jm_updateUrl_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (JR/invoke this :jm_updateHost_0)
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getHost_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getUserNameKey_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getUserName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getPasswordKey_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getPassword_0))
        (JR/fset this :url (JR/to-string-of @l_stringBuffer))))

    
(defn jm_getUrl_0 [this]
  (let []
        (JR/fget this :url)))

    
(defn jm_getJdbcDriver_0 [this]
  (let []
        (JR/fget this :jdbcDriver)))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getUserName_0 [this]
  (let []
        (JR/fget this :userName)))

    
(defn jm_getPassword_0 [this]
  (let []
        (JR/fget this :password)))

    
(defn jm_updateHost_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getSchema_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :SCHEMA_SEP))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getServer_0))
        (if (and (some? (JR/invoke this :jm_getPort_0)) (> (JR/slength (JR/invoke this :jm_getPort_0)) 1))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COLON))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getPort_0))))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/fset this :host (JR/to-string-of @l_stringBuffer))))

    
(defn jm_getHost_0 [this]
  (let []
        (JR/fget this :host)))

    
(defn jm_getSchema_0 [this]
  (let []
        (JR/fget this :schema)))

    
(defn jm_getServer_0 [this]
  (let []
        (JR/fget this :server)))

    
(defn jm_getPort_0 [this]
  (let []
        (JR/fget this :port)))

    
(defn jm_setJdbcDriver_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :jdbcDriver @l_value)))
(JR/signature 'DbConnectionInfo :jm_setJdbcDriver_1 "Ljava/lang/String;" 'jm_setJdbcDriver_1)

    
(defn jm_setName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :name @l_value)
        (JR/invoke this :jm_updateUrl_0)))
(JR/signature 'DbConnectionInfo :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_setUserName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :userName @l_value)
        (JR/invoke this :jm_updateUrl_0)))
(JR/signature 'DbConnectionInfo :jm_setUserName_1 "Ljava/lang/String;" 'jm_setUserName_1)

    
(defn jm_setPassword_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :password @l_value)
        (JR/invoke this :jm_updateUrl_0)))
(JR/signature 'DbConnectionInfo :jm_setPassword_1 "Ljava/lang/String;" 'jm_setPassword_1)

    
(defn jm_setSchema_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :schema @l_value)
        (JR/invoke this :jm_updateUrl_0)))
(JR/signature 'DbConnectionInfo :jm_setSchema_1 "Ljava/lang/String;" 'jm_setSchema_1)

    
(defn jm_setServer_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :server @l_value)
        (JR/invoke this :jm_updateUrl_0)))
(JR/signature 'DbConnectionInfo :jm_setServer_1 "Ljava/lang/String;" 'jm_setServer_1)

    
(defn jm_setPort_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :port @l_value)
        (JR/invoke this :jm_updateUrl_0)))
(JR/signature 'DbConnectionInfo :jm_setPort_1 "Ljava/lang/String;" 'jm_setPort_1)

    
(defn jm_getUserNameKey_0 [this]
  (let []
        (JR/fget this :USER_NAME_KEY)))

    
(defn jm_getPasswordKey_0 [this]
  (let []
        (JR/fget this :PASSWORD_KEY)))



