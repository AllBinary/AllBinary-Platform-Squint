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
;; package org.allbinary.logic.communication.log

(ns GuiLog (:require-macros [JR]))

(JR/register 'GuiLog nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (GuiLog/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logFormatUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :logFormatUtil (JR/scall 'LogFormatUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (GuiLog/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GuiLog)] (jinit_0 o) o))

    
(defn jm_showDialog_1 [this p_msg]
  (let [ l_msg p_msg l_error (volatile! nil) l_size (volatile! nil) l_x (volatile! nil) l_y (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_error (JR/jvm-new javax.swing.JDialog))
            (vreset! l_size (JR/imul (JR/slength l_msg) 9))
            (vreset! l_x @l_size)
            (if (> @l_x 550)
                (do
                (vreset! l_x 550)))
            (JR/invoke (JR/invoke @l_error :jm_getContentPane_0) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 1))
            (if (> @l_size 255)
                (do
                (vreset! l_y 550)
                (JR/invoke @l_error :jm_setSize_2 @l_x @l_y)
                (JR/invoke (JR/invoke @l_error :jm_getContentPane_0) :jm_add_1 (JR/jvm-new javax.swing.JScrollPane (JR/jvm-new javax.swing.JTextArea l_msg))))
                (if (> @l_size 0)
                (do
                (vreset! l_y 50)
                (JR/invoke @l_error :jm_setSize_2 @l_x @l_y)
                (JR/invoke (JR/invoke @l_error :jm_getContentPane_0) :jm_add_1 (JR/jvm-new javax.swing.JScrollPane (JR/jvm-new javax.swing.JLabel l_msg))))))
            (JR/invoke @l_error :jm_show_0))))
(JR/signature 'GuiLog :jm_showDialog_1 "Ljava/lang/String;" 'jm_showDialog_1)

    
(defn jm_put_3_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_ [this p_specialMessage p_anyType p_functionName]
  (let [ l_specialMessage p_specialMessage l_anyType p_anyType l_functionName p_functionName](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn (JR/invoke this :jm_put_4 l_specialMessage l_anyType l_functionName nil))))))
(JR/signature 'GuiLog :jm_put_3 "Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;" 'jm_put_3_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_)

(declare jm_put_3_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_ jm_put_3_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_)
(defn jm_put_3 [& jargs]
  (JR/overload "jm_put_3" [["Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;" jm_put_3_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_]["Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" jm_put_3_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_]] (rest jargs) jargs))

    
(defn jm_put_4_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_Ljava_lang_Exception_ [this p_specialMessage p_anyType p_functionName p_exception]
  (let [ l_specialMessage p_specialMessage l_anyType p_anyType l_functionName p_functionName l_exception p_exception l_data (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (vreset! l_data (JR/invoke (JR/fget this :logFormatUtil) :jm_get_4 l_specialMessage (JR/class-name l_anyType) l_functionName l_exception))
                (JR/invoke this :jm_showDialog_1 @l_data)
                (JR/println* @l_data)
                (JR/jreturn @l_data))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "put" @l_e)
                (JR/jreturn "Logging Error")) :else (throw jt)))))))))
(JR/signature 'GuiLog :jm_put_4 "Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Exception;" 'jm_put_4_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_Ljava_lang_Exception_)

(declare jm_put_4_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_Ljava_lang_Exception_ jm_put_4_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_Ljava_lang_Exception_)
(defn jm_put_4 [& jargs]
  (JR/overload "jm_put_4" [["Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Exception;" jm_put_4_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_Ljava_lang_Exception_]["Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;" jm_put_4_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_Ljava_lang_Exception_]] (rest jargs) jargs))

    
(defn jm_put_3_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_ [this p_specialMessage p_className p_functionName]
  (let [ l_specialMessage p_specialMessage l_className p_className l_functionName p_functionName](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn (JR/invoke this :jm_put_4 l_specialMessage l_className l_functionName nil))))))
(JR/signature 'GuiLog :jm_put_3 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_put_3_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_)

    
(defn jm_put_4_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_Ljava_lang_Exception_ [this p_specialMessage p_className p_functionName p_exception]
  (let [ l_specialMessage p_specialMessage l_className p_className l_functionName p_functionName l_exception p_exception l_data (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (vreset! l_data (JR/invoke (JR/fget this :logFormatUtil) :jm_get_4 l_specialMessage l_className l_functionName l_exception))
                (JR/invoke this :jm_showDialog_1 @l_data)
                (JR/println* @l_data)
                (JR/jreturn @l_data))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "put" @l_e)
                (JR/jreturn "Logging Error")) :else (throw jt)))))))))
(JR/signature 'GuiLog :jm_put_4 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;" 'jm_put_4_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_Ljava_lang_Exception_)



