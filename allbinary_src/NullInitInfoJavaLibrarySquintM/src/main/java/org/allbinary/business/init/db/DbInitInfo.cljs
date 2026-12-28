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

;;import org.allbinary.logic.communication.log.config.type.LogConfigTypes;
(ns DbInitInfo (:require-macros [JR]))

(JR/register 'DbInitInfo 'DbConnectionInfo '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
  this)

    
(defn jinit_2 [this p_initFileName p_read]
  (let [ l_initFileName p_initFileName l_read p_read]
        (DbConnectionInfo/jinit_0 this) (jinitfields this))
  this)

(defn jnew_2 [p_initFileName p_read ]
  (let [o (JR/alloc 'DbInitInfo)] (jinit_2 o p_initFileName p_read) o))

    
(defn jm_getUrl_0 [this]
  (let [ l_url (volatile! nil)]
        (vreset! l_url (JR/invoke-super 'DbConnectionInfo this :jm_getUrl_0))
        (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "Url: ") (JR/s @l_url)) this "getUrl")
        @l_url))

    
(defn jm_write_0 [this]
  (let []
        (JR/locking (JR/fget this :lockObject)
            nil)))

    
(defn jm_load_0 [this]
  (let []
        (JR/locking (JR/fget this :lockObject)
            nil)))

    
(defn jm_setHasRead_1 [this p_value]
  (let [ l_value p_value]
        (JR/locking (JR/fget this :lockObject)
            nil)))
(JR/signature 'DbInitInfo :jm_setHasRead_1 "Z" 'jm_setHasRead_1)



