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
;; package org.allbinary.content

(ns CommandUriAction (:require-macros [JR]))

(JR/register 'CommandUriAction nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (CommandUriAction/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'CommandUriAction)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (CommandUriAction/jstatic_instance)))

    
(defn jm_add_2 [this p_command p_url]
  (let [ l_command (volatile! p_command) l_url (volatile! p_url)]
        nil))
(JR/signature 'CommandUriAction :jm_add_2 "Ljavax/microedition/lcdui/Command;Ljava/lang/String;" 'jm_add_2)

    
(defn jm_process_1 [this p_command]
  (let [ l_command (volatile! p_command)]
        nil))
(JR/signature 'CommandUriAction :jm_process_1 "Ljavax/microedition/lcdui/Command;" 'jm_process_1)



