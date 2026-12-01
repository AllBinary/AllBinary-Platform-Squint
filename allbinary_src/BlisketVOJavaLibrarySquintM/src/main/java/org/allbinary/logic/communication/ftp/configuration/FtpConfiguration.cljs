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
;; package org.allbinary.logic.communication.ftp.configuration

(ns FtpConfiguration (:require-macros [JR]))

(JR/register 'FtpConfiguration nil '[FtpConfigurationInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ftpServer nil)
  (JR/fdefault this :ftpPath nil)
  (JR/fdefault this :ftpUserName nil)
  (JR/fdefault this :ftpPassword nil)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'FtpConfiguration)] (jinit_0 o) o))

    
(defn jinit_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    nil (jinitfields this)
        (JR/fset this :ftpServer (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'FtpConfigurationData "SERVER")))
        (JR/fset this :ftpPath (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'FtpConfigurationData "PATH")))
        (JR/fset this :ftpUserName (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'FtpConfigurationData "USERNAME")))
        (JR/fset this :ftpPassword (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'FtpConfigurationData "PASSWORD"))))
  this)

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'FtpConfiguration)] (jinit_1 o p_hashMap) o))

    
(defn jm_getServer_0 [this]
  (let []
        (JR/fget this :ftpServer)))

    
(defn jm_getPath_0 [this]
  (let []
        (JR/fget this :ftpPath)))

    
(defn jm_getUserName_0 [this]
  (let []
        (JR/fget this :ftpUserName)))

    
(defn jm_getPassword_0 [this]
  (let []
        (JR/fget this :ftpPassword)))

    
(defn jm_setServer_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :ftpServer @l_value)))
(JR/signature 'FtpConfiguration :jm_setServer_1 "Ljava/lang/String;" 'jm_setServer_1)

    
(defn jm_setPath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :ftpPath @l_value)))
(JR/signature 'FtpConfiguration :jm_setPath_1 "Ljava/lang/String;" 'jm_setPath_1)

    
(defn jm_setUserName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :ftpUserName @l_value)))
(JR/signature 'FtpConfiguration :jm_setUserName_1 "Ljava/lang/String;" 'jm_setUserName_1)

    
(defn jm_setPassword_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :ftpPassword @l_value)))
(JR/signature 'FtpConfiguration :jm_setPassword_1 "Ljava/lang/String;" 'jm_setPassword_1)



