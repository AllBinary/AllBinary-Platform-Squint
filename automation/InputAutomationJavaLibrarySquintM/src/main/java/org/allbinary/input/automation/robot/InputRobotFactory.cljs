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
;; package org.allbinary.input.automation.robot

(ns InputRobotFactory (:require-macros [JR]))

(JR/register 'InputRobotFactory nil '[])

(def jsv_inputRobotFactory (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_inputRobotFactory [] (JR/ensure-init jclinit-state jclinit) @jsv_inputRobotFactory)
(defn jstatic_set_inputRobotFactory [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_inputRobotFactory v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_inputRobotFactory (InputRobotFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :hashtable nil)
  (JR/fdefault this :helpSetListenerInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :hashtable (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (InputRobotFactory/jstatic_inputRobotFactory)))

    
(defn jinit_0 [this]
  (let [ l_graphenv (volatile! nil) l_screens (volatile! nil) l_inputRobotInterface (volatile! nil) l_i (volatile! nil) l_e (volatile! nil)]
    nil (jinitfields this)
        (try (do
            (vreset! l_graphenv (java.awt.GraphicsEnvironment/getLocalGraphicsEnvironment))
            (vreset! l_screens (JR/invoke @l_graphenv :jm_getScreenDevices_0))
            (vreset! l_inputRobotInterface nil)
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i (JR/alen @l_screens)) (do (JR/vinc l_i 1 :int false))
                (vreset! l_inputRobotInterface (InputRobot/jnew_1 (JR/aget* @l_screens @l_i)))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Adding Robot: ") (JR/s (JR/invoke @l_inputRobotInterface :jm_getName_0))) this "getRobots")
                (JR/invoke (JR/invoke this :jm_get_0) :jm_put_2 (JR/invoke @l_inputRobotInterface :jm_getName_0) @l_inputRobotInterface)))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Number Of Robots: ") (JR/s (JR/invoke (JR/fget this :hashtable) :jm_size_0))) this "getRobots"))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))) :else (throw jt))))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InputRobotFactory)] (jinit_0 o) o))

    
(defn jm_addListener_1 [this p_helpSetListenerInterface]
  (let [ l_helpSetListenerInterface (volatile! p_helpSetListenerInterface)]
        (JR/fset this :helpSetListenerInterface @l_helpSetListenerInterface)))
(JR/signature 'InputRobotFactory :jm_addListener_1 "Ljavax/help/event/HelpSetListener;" 'jm_addListener_1)

    
(defn jm_add_1 [this p_inputRobotInterface]
  (let [ l_inputRobotInterface (volatile! p_inputRobotInterface) l_helpSet (volatile! nil) l_helpSetEvent (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Adding InputRobotInterface: ") (JR/s (JR/invoke @l_inputRobotInterface :jm_getName_0))) this "add")
        (JR/invoke (JR/invoke this :jm_get_0) :jm_put_2 (JR/invoke @l_inputRobotInterface :jm_getName_0) @l_inputRobotInterface)
        (vreset! l_helpSet (JR/invoke @l_inputRobotInterface :jm_getHelpSet_0))
        (if (some? (JR/fget this :helpSetListenerInterface))
            (do
            (if (some? @l_helpSet)
                (do
                (if (not (JR/scall 'JavaHelpSetNotifier :jm_isNotified_1 @l_helpSet))
                    (do
                    (vreset! l_helpSetEvent (JR/jvm-new javax.help.event.HelpSetEvent this @l_helpSet javax.help.event.HelpSetEvent/HELPSET_ADDED))
                    (JR/invoke (JR/fget this :helpSetListenerInterface) :jm_helpSetAdded_1 @l_helpSetEvent))))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Null HelpSet For: ") (JR/s (JR/invoke @l_inputRobotInterface :jm_getName_0))) this "add"))))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "No HelpSet Listener" this "add")))))
(JR/signature 'InputRobotFactory :jm_add_1 "Lorg/allbinary/input/automation/robot/InputRobotInterface;" 'jm_add_1)

    
(defn jm_loadLibraries_0 [this]
  (let [ l_set (volatile! nil) l_nameArray (volatile! nil) l_size (volatile! nil) l_inputRobotInterface (volatile! nil) l_index (volatile! nil)]
        (vreset! l_set (JR/invoke (JR/invoke this :jm_get_0) :jm_keySet_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Loading Libraries" this "loadLibraries")
        (vreset! l_nameArray (JR/invoke @l_set :jm_toArray_0))
        (vreset! l_size (JR/alen @l_nameArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_inputRobotInterface (JR/invoke (InputRobotFactory/jm_getInstance_0) :jm_get_1 (JR/aget* @l_nameArray @l_index)))
            (InputRobotFactory/jm_loadLibrary_1 @l_inputRobotInterface)))))

    
(defn jm_loadLibraries_1 [p_collection]
  (let [this nil l_collection (volatile! p_collection) l_logUtil (volatile! nil) l_iterator (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (JR/invoke @l_logUtil :jm_putF_3 "Loading Libraries" "InputRobotFactory" "loadLibraries")
        (vreset! l_iterator (JR/invoke @l_collection :jm_iterator_0))
        (JR/jwhile false false (JR/invoke @l_iterator :jm_hasNext_0)
            (InputRobotFactory/jm_loadLibrary_1 (JR/invoke @l_iterator :jm_next_0)))))

    
(defn jm_loadLibrary_1 [p_inputRobotInterface]
  (let [this nil l_inputRobotInterface (volatile! p_inputRobotInterface) l_logUtil (volatile! nil) l_securedNativeLibraryInterface (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (if (JR/scall 'InterfaceUtil :jm_isImplemented_2 (JR/class-literal 'SecuredNativeLibraryInterface) @l_inputRobotInterface)
            (do
            (JR/invoke @l_logUtil :jm_putF_3 (str (JR/s "Loading Library: ") (JR/s (JR/invoke @l_inputRobotInterface :jm_getName_0))) "InputRobotFactory" "loadLibraries")
            (vreset! l_securedNativeLibraryInterface @l_inputRobotInterface)
            (JR/invoke @l_securedNativeLibraryInterface :jm_load_0)))))

    
(defn jm_unloadLibraries_0 [this]
  (let [ l_set (volatile! nil) l_inputRobotInterface (volatile! nil) l_inputRobotArray (volatile! nil) l_size (volatile! nil) l_securedNativeLibraryInterface (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Unloading Libraries" this "unloadLibraries")
        (vreset! l_set (JR/invoke (JR/invoke this :jm_get_0) :jm_keySet_0))
        (vreset! l_inputRobotInterface nil)
        (vreset! l_inputRobotArray (JR/invoke @l_set :jm_toArray_0))
        (vreset! l_size (JR/alen @l_inputRobotArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_inputRobotInterface (JR/invoke this :jm_get_1 (JR/aget* @l_inputRobotArray @l_index)))
            (if (JR/scall 'InterfaceUtil :jm_isImplemented_2 (JR/class-literal 'SecuredNativeLibraryInterface) @l_inputRobotInterface)
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Unloading Library: ") (JR/s (JR/invoke @l_inputRobotInterface :jm_getName_0))) this "unloadLibraries")
                (vreset! l_securedNativeLibraryInterface @l_inputRobotInterface)
                (JR/invoke @l_securedNativeLibraryInterface :jm_unload_0)))))))

    
(defn jm_get_0 [this]
  (let []
        (JR/fget this :hashtable)))

    
(defn jm_get_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Getting Robot: ") (JR/s @l_name)) this "getRobots")
        (JR/invoke (JR/fget this :hashtable) :jm_get_1 @l_name)))
(JR/signature 'InputRobotFactory :jm_get_1 "Ljava/lang/String;" 'jm_get_1)



