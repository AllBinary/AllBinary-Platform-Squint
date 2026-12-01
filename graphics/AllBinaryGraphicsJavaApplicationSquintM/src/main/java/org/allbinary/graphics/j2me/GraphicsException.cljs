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
;; package org.allbinary.graphics.j2me

(ns GraphicsException (:require-macros [JR]))

(JR/register 'GraphicsException 'java.lang.Exception '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :guiLog nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :guiLog (JR/scall 'GuiLog :jm_getInstance_0))
  this)

    
(defn jinit_3_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_ [this p_msg p_obj p_method]
  (let [ l_msg (volatile! p_msg) l_obj (volatile! p_obj) l_method (volatile! p_method) l_e (volatile! nil)]
        (JR/jsuper-init this 'java.lang.Exception [@l_msg]) (jinitfields this)
        (try (do
            (JR/invoke (JR/fget this :guiLog) :jm_showDialog_1 @l_msg)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 @l_msg @l_obj @l_method this))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            nil) :else (throw jt))))))
  this)

(declare jinit_3_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_ jinit_3_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_)
(defn jinit_3 [& jargs]
  (JR/overload "jinit_3" [["Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;" jinit_3_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_]["Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" jinit_3_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_]] (rest jargs) jargs))

(defn jnew_3 [p_msg p_obj p_method ]
  (let [o (JR/alloc 'GraphicsException)] (jinit_3 o p_msg p_obj p_method) o))

    
(defn jinit_3_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_ [this p_msg p_className p_method]
  (let [ l_msg (volatile! p_msg) l_className (volatile! p_className) l_method (volatile! p_method) l_e (volatile! nil)]
        (JR/jsuper-init this 'java.lang.Exception [@l_msg]) (jinitfields this)
        (try (do
            (JR/invoke (JR/fget this :guiLog) :jm_showDialog_1 @l_msg)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 @l_msg @l_className @l_method this))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            nil) :else (throw jt))))))
  this)



