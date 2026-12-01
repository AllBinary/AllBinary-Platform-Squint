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

(ns FtpConfigurationMapping (:require-macros [JR]))

(JR/register 'FtpConfigurationMapping nil '[TableMappingInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ftpConfigurationInterface nil)
  this)

    
(defn jinit_1 [this p_ftpConfigurationInterface]
  (let [ l_ftpConfigurationInterface (volatile! p_ftpConfigurationInterface)]
    nil (jinitfields this)
        (JR/fset this :ftpConfigurationInterface @l_ftpConfigurationInterface))
  this)

(defn jnew_1 [p_ftpConfigurationInterface ]
  (let [o (JR/alloc 'FtpConfigurationMapping)] (jinit_1 o p_ftpConfigurationInterface) o))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'FtpConfigurationData "SERVER") (JR/invoke (JR/fget this :ftpConfigurationInterface) :jm_getServer_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'FtpConfigurationData "USERNAME") (JR/invoke (JR/fget this :ftpConfigurationInterface) :jm_getUserName_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'FtpConfigurationData "PASSWORD") (JR/invoke (JR/fget this :ftpConfigurationInterface) :jm_getPassword_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'FtpConfigurationData "PATH") (JR/invoke (JR/fget this :ftpConfigurationInterface) :jm_getPath_0))
        @l_hashMap))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/sget 'FtpConfigurationData "NAME")))

    
(defn jm_toVector_0 [this]
  (let [ l_vector (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke (JR/fget this :ftpConfigurationInterface) :jm_getServer_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke (JR/fget this :ftpConfigurationInterface) :jm_getUserName_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke (JR/fget this :ftpConfigurationInterface) :jm_getPassword_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke (JR/fget this :ftpConfigurationInterface) :jm_getPath_0))
        @l_vector))



