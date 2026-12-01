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
  (JR/fdefault this :hashtable nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :hashtable (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))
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
        (JR/invoke (JR/fget this :hashtable) :jm_put_2 @l_command @l_url)))
(JR/signature 'CommandUriAction :jm_add_2 "Ljavax/microedition/lcdui/Command;Ljava/lang/String;" 'jm_add_2)

    
(defn jm_process_1 [this p_command]
  (let [ l_command (volatile! p_command) l_intent (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_intent (JR/invoke this :jm_getIntent_1 @l_command))
            (JR/invoke (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getContext_0) :jm_startActivity_1 @l_intent))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :PROCESS) @l_e)) :else (throw jt)))))))
(JR/signature 'CommandUriAction :jm_process_1 "Ljavax/microedition/lcdui/Command;" 'jm_process_1)

    
(defn jm_getIntent_1 [this p_command]
  (let [ l_command (volatile! p_command) l_url (volatile! nil) l_uri (volatile! nil) l_intent (volatile! nil)]
        (vreset! l_url (JR/invoke (JR/fget this :hashtable) :jm_get_1 @l_command))
        (vreset! l_uri (JR/scall 'Uri :jm_parse_1 @l_url))
        (vreset! l_intent (Intent/jnew_2 (JR/sget 'Intent "ACTION_VIEW") @l_uri))
        @l_intent))
(JR/signature 'CommandUriAction :jm_getIntent_1 "Ljavax/microedition/lcdui/Command;" 'jm_getIntent_1)



