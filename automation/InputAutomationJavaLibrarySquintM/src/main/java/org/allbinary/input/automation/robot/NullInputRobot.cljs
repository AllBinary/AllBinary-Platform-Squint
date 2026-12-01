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

(ns NullInputRobot (:require-macros [JR]))

(JR/register 'NullInputRobot 'AbstractInputRobot '[InputRobotInterface])

(def jsv_LIBRARY_NAME (atom nil))
(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_LIBRARY_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_LIBRARY_NAME)
(defn jstatic_set_LIBRARY_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LIBRARY_NAME v))
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_LIBRARY_NAME "null")
    (reset! jsv_NAME "NULL")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
        (AbstractInputRobot/jinit_1 this nil) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'NullInputRobot)] (jinit_0 o) o))

    
(defn jm_getName_0 [this]
  (let []
        (NullInputRobot/jstatic_NAME)))

    
(defn jm_getHelpSet_0 [this]
  (let []
        nil))

    
(defn jm_getMousePoint_0 [this]
  (let []
        (JR/scall 'PointFactory :jm_getInstance_2 0 0)))

    
(defn jm_keyPress_1 [this p_keycode]
  (let [ l_keycode (volatile! p_keycode)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "KeyCode: ") (JR/s @l_keycode)) this "keyPress")))
(JR/signature 'NullInputRobot :jm_keyPress_1 "Ljava/lang/Integer;" 'jm_keyPress_1)

    
(defn jm_keyRelease_1 [this p_keycode]
  (let [ l_keycode (volatile! p_keycode)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "KeyCode: ") (JR/s @l_keycode)) this "keyRelease")))
(JR/signature 'NullInputRobot :jm_keyRelease_1 "Ljava/lang/Integer;" 'jm_keyRelease_1)

    
(defn jm_mouseMove_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "X: ") (JR/s @l_x))) (JR/s " Y: "))) (JR/s @l_y)) this "mouseMove")))
(JR/signature 'NullInputRobot :jm_mouseMove_2 "Ljava/lang/Integer;Ljava/lang/Integer;" 'jm_mouseMove_2)

    
(defn jm_mousePress_1 [this p_buttons]
  (let [ l_buttons (volatile! p_buttons)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Buttons: ") (JR/s @l_buttons)) this "mousePress")))
(JR/signature 'NullInputRobot :jm_mousePress_1 "Ljava/lang/Integer;" 'jm_mousePress_1)

    
(defn jm_mouseRelease_1 [this p_buttons]
  (let [ l_buttons (volatile! p_buttons)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Buttons: ") (JR/s @l_buttons)) this "mouseRelease")))
(JR/signature 'NullInputRobot :jm_mouseRelease_1 "Ljava/lang/Integer;" 'jm_mouseRelease_1)

    
(defn jm_createScreenCapture_1 [this p_screenRect]
  (let [ l_screenRect (volatile! p_screenRect)]
        nil))
(JR/signature 'NullInputRobot :jm_createScreenCapture_1 "Ljava/awt/Rectangle;" 'jm_createScreenCapture_1)

    
(defn jm_delay_1 [this p_ms]
  (let [ l_ms (volatile! p_ms)]
        nil))
(JR/signature 'NullInputRobot :jm_delay_1 "Ljava/lang/Integer;" 'jm_delay_1)

    
(defn jm_getAutoDelay_0 [this]
  (let []
        (int (JR/unchecked-negate (JR/c2i 1)))))

    
(defn jm_getPixelColor_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y)]
        nil))
(JR/signature 'NullInputRobot :jm_getPixelColor_2 "Ljava/lang/Integer;Ljava/lang/Integer;" 'jm_getPixelColor_2)

    
(defn jm_isAutoWaitForIdle_0 [this]
  (let []
        false))

    
(defn jm_mouseWheel_1 [this p_wheelAmt]
  (let [ l_wheelAmt (volatile! p_wheelAmt)]
        nil))
(JR/signature 'NullInputRobot :jm_mouseWheel_1 "Ljava/lang/Integer;" 'jm_mouseWheel_1)

    
(defn jm_setAutoDelay_1 [this p_ms]
  (let [ l_ms (volatile! p_ms)]
        nil))
(JR/signature 'NullInputRobot :jm_setAutoDelay_1 "Ljava/lang/Integer;" 'jm_setAutoDelay_1)

    
(defn jm_setAutoWaitForIdle_1 [this p_isOn]
  (let [ l_isOn (volatile! p_isOn)]
        nil))
(JR/signature 'NullInputRobot :jm_setAutoWaitForIdle_1 "Z" 'jm_setAutoWaitForIdle_1)

    
(defn jm_toString_0 [this]
  (let []
        "DirectXWindowsInputRobot"))

    
(defn jm_waitForIdle_0 [this]
  (let []
        nil))

    
(defn jm_mouseMove_1 [this p_point]
  (let [ l_point (volatile! p_point)]
        (JR/invoke-super 'AbstractInputRobot this :jm_mouseMove_1 @l_point)))
(JR/signature 'NullInputRobot :jm_mouseMove_1 "Ljava/awt/Point;" 'jm_mouseMove_1)

    
(defn jm_mouseMoveToTarget_1 [this p_rectangle]
  (let [ l_rectangle (volatile! p_rectangle)]
        (JR/invoke-super 'AbstractInputRobot this :jm_mouseMoveToTarget_1 @l_rectangle)))
(JR/signature 'NullInputRobot :jm_mouseMoveToTarget_1 "Ljava/awt/Rectangle;" 'jm_mouseMoveToTarget_1)

    
(defn jm_mouseMoveToTarget_3 [this p_rectangle p_x p_y]
  (let [ l_rectangle (volatile! p_rectangle) l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/invoke-super 'AbstractInputRobot this :jm_mouseMoveToTarget_3 @l_rectangle @l_x @l_y)))
(JR/signature 'NullInputRobot :jm_mouseMoveToTarget_3 "Ljava/awt/Rectangle;Ljava/lang/Integer;Ljava/lang/Integer;" 'jm_mouseMoveToTarget_3)



