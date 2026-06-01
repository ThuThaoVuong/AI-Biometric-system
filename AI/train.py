import argparse
import sys
import os
from ultralytics import YOLO

def main():
    parser = argparse.ArgumentParser()
    # Các tham số cấu hình từ thực thể TrainingModel
    parser.add_argument('--id', type=str, required=True)
    parser.add_argument('--model_path', type=str, required=True) # Đường dẫn file .pt gốc
    parser.add_argument('--data', type=str, required=True)       # Đường dẫn file data.yaml
    parser.add_argument('--epochs', type=int, default=10)
    parser.add_argument('--lr', type=float, default=0.01)       # learningRate
    parser.add_argument('--batch', type=int, default=4)         # batchSize
    
    args = parser.parse_args()

    try:
        # Load kiến trúc mô hình từ baseModelId mà Java đã tìm ra đường dẫn
        model = YOLO(args.model_path)

        # Huấn luyện thật với Hyperparameters
        results = model.train(
            data=args.data,
            epochs=args.epochs,
            lr0=args.lr,           # Thiết lập Learning Rate khởi đầu
            batch=args.batch,
            imgsz=640,
            project='runs/train',
            name=f'exp_{args.id}',
            device='cpu',          # Đổi thành '0' nếu có GPU NVIDIA
            exist_ok=True          # Ghi đè nếu thư mục đã tồn tại
        )

        # Trích xuất kết quả sau khi train thành công
        accuracy = results.results_dict['metrics/mAP50(B)']
        save_path = os.path.abspath(os.path.join('runs', 'train', f'exp_{args.id}', 'weights', 'best.pt'))

        # In kết quả theo format để Java dễ parse
        print(f"\n---TRAINING_RESULT---")
        print(f"STATUS:COMPLETED")
        print(f"ACCURACY:{accuracy}")
        print(f"SAVE_PATH:{save_path}")
        print(f"----------------------")

    except Exception as e:
        print(f"\nSTATUS:FAILED")
        print(f"ERROR:{str(e)}")
        sys.exit(1)

if __name__ == "__main__":
    main()