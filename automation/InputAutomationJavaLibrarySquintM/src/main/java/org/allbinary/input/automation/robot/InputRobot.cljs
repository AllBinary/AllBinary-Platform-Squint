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

(ns InputRobot (:require-macros [JR]))

(JR/register 'InputRobot nil '[InputRobotInterface])

(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "Java Robot")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :robot nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_graphicsDevice]
  (let [ l_graphicsDevice (volatile! p_graphicsDevice)]
    nil (jinitfields this)
        (JR/fset this :robot (JR/jvm-new java.awt.Robot @l_graphicsDevice)))
  this)

(defn jnew_1 [p_graphicsDevice ]
  (let [o (JR/alloc 'InputRobot)] (jinit_1 o p_graphicsDevice) o))

    
(defn jm_getName_0 [this]
  (let []
        (InputRobot/jstatic_NAME)))

    
(defn jm_getHelpSet_0 [this]
  (let []
        nil))

    
(defn jm_getMousePoint_0 [this]
  (let [ l_point (volatile! nil)]
        (vreset! l_point (JR/invoke (java.awt.MouseInfo/getPointerInfo) :jm_getLocation_0))
        @l_point))

    
(defn jm_mouseMoveToTarget_3 [this p_rectangle p_x p_y]
  (let [ l_rectangle (volatile! p_rectangle) l_x (volatile! p_x) l_y (volatile! p_y) l_point (volatile! nil) l_message (volatile! nil)]
        (vreset! l_point (JR/scall 'PointHelper :jm_getCenterPoint_1 @l_rectangle))
        (JR/invoke (JR/fget this :robot) :jm_mouseMove_2 (JR/add (JR/fget @l_point :x) @l_x) (JR/add (JR/fget @l_point :y) @l_y))
        (vreset! l_message (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Moved Mouse To: x: ") :jm_appendint_1 (JR/fget @l_point :x)) :jm_append_1 " y: ") :jm_appendint_1 (JR/fget @l_point :y)) :jm_append_1 " in the middle of: ") :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_rectangle))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_message this "moveMouseToTarget")))
(JR/signature 'InputRobot :jm_mouseMoveToTarget_3 "Ljava/awt/Rectangle;Ljava/lang/Integer;Ljava/lang/Integer;" 'jm_mouseMoveToTarget_3)

    
(defn jm_mouseMove_1 [this p_point]
  (let [ l_point (volatile! p_point)]
        (JR/invoke this :jm_mouseMove_2 (JR/fget @l_point :x) (JR/fget @l_point :y))))
(JR/signature 'InputRobot :jm_mouseMove_1 "Ljava/awt/Point;" 'jm_mouseMove_1)

    
(defn jm_mouseMove_2_oII [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y) l_message (volatile! nil)]
        (JR/invoke (JR/fget this :robot) :jm_mouseMove_2 @l_x @l_y)
        (vreset! l_message (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Moved Mouse To: x: ") :jm_appendint_1 @l_x) :jm_append_1 " y: ") :jm_appendint_1 @l_y)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_message this "moveMouse")))
(JR/signature 'InputRobot :jm_mouseMove_2 "II" 'jm_mouseMove_2_oII)

(declare jm_mouseMove_2_oII jm_mouseMove_2_oLjava_lang_Integer_Ljava_lang_Integer_)
(defn jm_mouseMove_2 [& jargs]
  (JR/overload "jm_mouseMove_2" [["II" jm_mouseMove_2_oII]["Ljava/lang/Integer;Ljava/lang/Integer;" jm_mouseMove_2_oLjava_lang_Integer_Ljava_lang_Integer_]] (rest jargs) jargs))

    
(defn jm_mouseMoveToTarget_1 [this p_rectangle]
  (let [ l_rectangle (volatile! p_rectangle)]
        (JR/invoke this :jm_mouseMoveToTarget_3 @l_rectangle 0 0)))
(JR/signature 'InputRobot :jm_mouseMoveToTarget_1 "Ljava/awt/Rectangle;" 'jm_mouseMoveToTarget_1)

    
(defn jm_createScreenCapture_1 [this p_screenRect]
  (let [ l_screenRect (volatile! p_screenRect)]
        (JR/invoke (JR/fget this :robot) :jm_createScreenCapture_1 @l_screenRect)))
(JR/signature 'InputRobot :jm_createScreenCapture_1 "Ljava/awt/Rectangle;" 'jm_createScreenCapture_1)

    
(defn jm_delay_1 [this p_ms]
  (let [ l_ms (volatile! p_ms)]
        (JR/invoke (JR/fget this :robot) :jm_delay_1 @l_ms)))
(JR/signature 'InputRobot :jm_delay_1 "Ljava/lang/Integer;" 'jm_delay_1)

    
(defn jm_getAutoDelay_0 [this]
  (let []
        (JR/invoke (JR/fget this :robot) :jm_getAutoDelay_0)))

    
(defn jm_getPixelColor_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/invoke (JR/fget this :robot) :jm_getPixelColor_2 @l_x @l_y)))
(JR/signature 'InputRobot :jm_getPixelColor_2 "Ljava/lang/Integer;Ljava/lang/Integer;" 'jm_getPixelColor_2)

    
(defn jm_isAutoWaitForIdle_0 [this]
  (let []
        (JR/invoke (JR/fget this :robot) :jm_isAutoWaitForIdle_0)))

    
(defn jm_keyPress_1 [this p_keycode]
  (let [ l_keycode (volatile! p_keycode)]
        (JR/invoke (JR/fget this :robot) :jm_keyPress_1 @l_keycode)))
(JR/signature 'InputRobot :jm_keyPress_1 "Ljava/lang/Integer;" 'jm_keyPress_1)

    
(defn jm_keyRelease_1 [this p_keycode]
  (let [ l_keycode (volatile! p_keycode)]
        (JR/invoke (JR/fget this :robot) :jm_keyRelease_1 @l_keycode)))
(JR/signature 'InputRobot :jm_keyRelease_1 "Ljava/lang/Integer;" 'jm_keyRelease_1)

    
(defn jm_mouseMove_2_oLjava_lang_Integer_Ljava_lang_Integer_ [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/invoke (JR/fget this :robot) :jm_mouseMove_2 @l_x @l_y)))
(JR/signature 'InputRobot :jm_mouseMove_2 "Ljava/lang/Integer;Ljava/lang/Integer;" 'jm_mouseMove_2_oLjava_lang_Integer_Ljava_lang_Integer_)

    
(defn jm_mousePress_1 [this p_buttons]
  (let [ l_buttons (volatile! p_buttons)]
        (JR/invoke (JR/fget this :robot) :jm_mousePress_1 @l_buttons)))
(JR/signature 'InputRobot :jm_mousePress_1 "Ljava/lang/Integer;" 'jm_mousePress_1)

    
(defn jm_mouseRelease_1 [this p_buttons]
  (let [ l_buttons (volatile! p_buttons)]
        (JR/invoke (JR/fget this :robot) :jm_mouseRelease_1 @l_buttons)))
(JR/signature 'InputRobot :jm_mouseRelease_1 "Ljava/lang/Integer;" 'jm_mouseRelease_1)

    
(defn jm_mouseWheel_1 [this p_wheelAmt]
  (let [ l_wheelAmt (volatile! p_wheelAmt)]
        (JR/invoke (JR/fget this :robot) :jm_mouseWheel_1 @l_wheelAmt)))
(JR/signature 'InputRobot :jm_mouseWheel_1 "Ljava/lang/Integer;" 'jm_mouseWheel_1)

    
(defn jm_setAutoDelay_1 [this p_ms]
  (let [ l_ms (volatile! p_ms)]
        (JR/invoke (JR/fget this :robot) :jm_setAutoDelay_1 @l_ms)))
(JR/signature 'InputRobot :jm_setAutoDelay_1 "Ljava/lang/Integer;" 'jm_setAutoDelay_1)

    
(defn jm_setAutoWaitForIdle_1 [this p_isOn]
  (let [ l_isOn (volatile! p_isOn)]
        (JR/invoke (JR/fget this :robot) :jm_setAutoWaitForIdle_1 @l_isOn)))
(JR/signature 'InputRobot :jm_setAutoWaitForIdle_1 "Z" 'jm_setAutoWaitForIdle_1)

    
(defn jm_toString_0 [this]
  (let []
        (JR/to-string-of (JR/fget this :robot))))

    
(defn jm_waitForIdle_0 [this]
  (let []
        (JR/invoke (JR/fget this :robot) :jm_waitForIdle_0)))

    
(defn jm_on_0 [this]
  (let []
        nil))

    
(defn jm_off_0 [this]
  (let []
        nil))



